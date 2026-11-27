package com.example.GenAILearning.aiTools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Collectors;

@Component
public class WebsiteTools {
    private final Path outputDir = Paths.get("generated-website").toAbsolutePath().normalize();

    @Tool(description = "Creates or overwrites website files such as index.html,style.css, or script.jss")
    public String writeFile(
            @ToolParam(description = "The name of the file eg. index.html,style.css etc") String fileName,
            @ToolParam(description = "The complete source code to write into the file") String content){
            try{
                Files.createDirectories(outputDir);
                Path targetPath = outputDir.resolve(fileName).normalize();
                if(!targetPath.startsWith(outputDir)){
                    return "Erros: Invalid file path";
                }
                Files.writeString(targetPath,content);
                System.out.println("Ai tool executed : created" + fileName);
                return "Successfully Created File: "+fileName;

            }catch(IOException e){
                return "fAILED TO write FILE: "+ e.getMessage();
            }

    }
    @Tool(description = "Lists all files currently inside the generated-website folder.")
    public String listFiles() {
        try {
            if (!Files.exists(outputDir)) {
                return "No files exist yet.";
            }
            try (var stream = Files.list(outputDir)) {
                String files = stream
                        .map(path -> path.getFileName().toString())
                        .collect(Collectors.joining(", "));
                return files.isEmpty() ? "Folder is empty." : files;
            }
        } catch (IOException e) {
            return "Failed to list files: " + e.getMessage();
        }
    }
}
