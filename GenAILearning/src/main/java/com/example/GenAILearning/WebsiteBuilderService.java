package com.example.GenAILearning;

import com.example.GenAILearning.aiTools.WebsiteTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class WebsiteBuilderService {
    private final ChatClient chatClient;
    private final WebsiteTools websiteTools;

    public WebsiteBuilderService(ChatClient.Builder builder, WebsiteTools websiteTools){
        this.chatClient = builder.build();
        this.websiteTools = websiteTools;
    }
    public String buildWebsite(String userRequest){
        return chatClient.prompt().system("""
                You are an expert frontend web developer. When the user asks for a website,
                use the writeFile tool to create index.html and style.css (and script.js if needed). Do not just
                paste code in your text reply-actually save the files using your tools, then briefly summarize what you built""").user(userRequest).tools(websiteTools).call().content();
    }
}
