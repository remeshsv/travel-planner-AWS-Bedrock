package com.remesh.travelplanner.service;

import com.remesh.travelplanner.dto.RecommendationRequest;
import com.remesh.travelplanner.dto.RecommendationResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class RecommendationService {

    private final ChatClient chat;

    public RecommendationService(ChatClient chatClient) {
        this.chat = chatClient;
    }


    public RecommendationResponse generate(RecommendationRequest req) {
        var system = """
            You are a friendly, practical travel planner.
            Return a concise summary and a structured day-by-day itinerary.
            Budget in USD, and tips for {people} travelers. 
            Consider time of travel between destinations and time for rest and meals.
            Avoid unsafe suggestions; highlight seasonality and local etiquette.
            Keep the text summary under ~200 words.
            """;

        var user = """
            Destination: {place}
            Travellers: {people}
            Date (start or month): {date}

            Please suggest 3–5 highlights, a sample 3-day plan, approximate costs,
            and key do’s & don’ts.
            """;

        // Call the model with structured output
        return chat
                .prompt()
                .system(s -> s.text(system).params(Map.of("people", req.people())))
                .user(u -> u.text(user).params(Map.of(
                        "place", req.place(),
                        "people", req.people(),
                        "date", req.date()
                )))
                .call()
                .entity(RecommendationResponse.class);
    }
}

