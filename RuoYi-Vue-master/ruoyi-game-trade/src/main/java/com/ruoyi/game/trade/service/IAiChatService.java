package com.ruoyi.game.trade.service;

public interface IAiChatService {

    /**
     * 发送消息给 AI 并获取回复
     *
     * @param userMessage 用户消息
     * @return AI 回复
     */
    String chat(String userMessage);
}
