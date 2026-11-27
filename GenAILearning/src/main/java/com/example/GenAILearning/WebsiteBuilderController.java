package com.example.GenAILearning;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WebsiteBuilderController {
    private final WebsiteBuilderService websiteBuilderService;
    public WebsiteBuilderController(WebsiteBuilderService websiteBuilderService){
        this.websiteBuilderService = websiteBuilderService;
    }
    @GetMapping("/build")
    public String build(@RequestParam String prompt){
        return websiteBuilderService.buildWebsite(prompt);
    }
}
