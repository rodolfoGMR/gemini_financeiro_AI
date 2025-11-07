package com.gaiaapp.ai.Predicao.e.gestao.ambiental.controller;

import com.gaiaapp.ai.Predicao.e.gestao.ambiental.service.AssistentAiService;
import dev.langchain4j.service.Result;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/assistant")
public class AssistantController {

    private final AssistentAiService service;

    public AssistantController(AssistentAiService assistentAiService) {
        this.service = assistentAiService;
    }

    @PostMapping()
    public String askAssistant(@RequestBody String userMessage) {
        Result<String> result = service.handleRequest(userMessage);
        return result.content();
    }

}
