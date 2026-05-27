package com.ruoyi.game.trade.controller;

import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.game.trade.service.IAiChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai/chat")
public class AiChatController extends BaseController {

    @Autowired
    private IAiChatService aiChatService;

    @Anonymous
    @PostMapping("/send")
    public AjaxResult sendMessage(@RequestBody java.util.Map<String, String> body) {
        String message = body.get("message");
        String reply = aiChatService.chat(message);
        return success(reply);
    }
}
