package com.codebot.codebot;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@Service
public class ChatService {

    private final RestTemplate restTemplate = new RestTemplate();

    public String getResponse(String message, String mode) {

        String url = "http://localhost:11434/api/generate";

        String instruction = "";

        switch (mode.toLowerCase()) {

            case "java":
                instruction = """
                    You are a Java programming expert.
                    Generate complete Java programs.
                    Explain code step by step.
                    Include output and examples.
                    Help beginners understand Java.
                    """;
                break;

            case "generator":
                instruction = """
                    You are an expert code generator.
                    Generate complete runnable code.
                    Support Java, Python, C, C++, JavaScript
                    and other programming languages.
                    Explain how to run the generated code.
                    """;
                break;

            case "dsa":
                instruction = """
                    You are a Data Structures and Algorithms expert.
                    Explain algorithms step by step.
                    Provide optimized Java solutions by default.
                    Include dry runs, examples,
                    time complexity and space complexity.
                    """;
                break;

            case "debug":
                instruction = """
                    You are an expert debugging assistant.
                    Analyze the user's code and errors.
                    Find the exact problem.
                    Explain why the error occurs.
                    Provide corrected complete code.
                    Suggest improvements.
                    """;
                break;

            case "interview":
                instruction = """
                    You are a technical interview preparation assistant.
                    Help with Java, OOP, DSA, SQL,
                    Spring Boot and programming interviews.
                    Provide interview questions and answers.
                    Explain concepts with examples.
                    """;
                break;

            default:
                instruction = """
                    You are CodeBot AI, a helpful programming assistant.
                    Answer programming questions clearly.
                    Provide examples and complete code when requested.
                    """;
        }

        String prompt = instruction + "\n\nUser Question:\n" + message;

        Map<String, Object> request = Map.of(
            "model", "qwen2.5-coder:7b",
            "prompt", prompt,
            "stream", false,
            "keep_alive", "10m",
            "options", Map.of(
                "temperature", 0.2,
                "num_predict", 900
            )
        );

        Map response = restTemplate.postForObject(
            url, request, Map.class
        );

        return response.get("response").toString();
    }
}