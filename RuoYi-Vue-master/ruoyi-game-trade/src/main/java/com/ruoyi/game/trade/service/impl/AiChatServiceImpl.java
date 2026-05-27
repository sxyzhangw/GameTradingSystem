package com.ruoyi.game.trade.service.impl;

import com.alibaba.dashscope.aigc.generation.Generation;
import com.alibaba.dashscope.aigc.generation.GenerationOutput;
import com.alibaba.dashscope.aigc.generation.GenerationParam;
import com.alibaba.dashscope.aigc.generation.GenerationResult;
import com.alibaba.dashscope.common.Message;
import com.alibaba.dashscope.common.Role;
import com.ruoyi.game.trade.service.IAiChatService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class AiChatServiceImpl implements IAiChatService {

    @Value("${ai.chat.api-key}")
    private String apiKey;

    @Value("${ai.chat.model}")
    private String model;

    @Value("${ai.chat.system-prompt}")
    private String systemPrompt;

    @Override
    public String chat(String userMessage) {
        if (userMessage == null || userMessage.trim().isEmpty()) {
            return "请输入您的问题";
        }

        try {
            Generation gen = new Generation();

            // 系统消息
            Message systemMsg = Message.builder()
                    .role(Role.SYSTEM.getValue())
                    .content(systemPrompt)
                    .build();

            // 用户消息
            Message userMsg = Message.builder()
                    .role(Role.USER.getValue())
                    .content(userMessage.trim())
                    .build();

            // 构建请求参数
            GenerationParam param = GenerationParam.builder()
                    .model(model)
                    .messages(Arrays.asList(systemMsg, userMsg))
                    .apiKey(apiKey)
                    .resultFormat(GenerationParam.ResultFormat.MESSAGE)
                    .build();

            // 调用 API
            GenerationResult result = gen.call(param);
            GenerationOutput output = result.getOutput();

            return output.getChoices().get(0).getMessage().getContent();

        } catch (Exception e) {
            e.printStackTrace();
            return "抱歉，AI 服务暂时不可用，请联系人工客服（错误：" + e.getMessage() + "）";
        }
    }
}
