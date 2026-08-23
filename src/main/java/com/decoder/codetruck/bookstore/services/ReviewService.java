package com.decoder.codetruck.bookstore.services;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {

    private static final int MAX_REVIEW_LENGTH = 500;

    private static final String PROMPT_TEMPLATE = """
            Escreva um resumo objetivo e direto do livro "%s", em portugues.
            Use apenas o seu proprio conhecimento sobre a obra.
            Nao emita opinioes e nao repita o titulo do livro na resposta.
            A resposta deve ter no maximo 500 caracteres.
            """;

    private final ChatClient chatClient;

    public ReviewService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    // Asks the LLM for a short review of the given book title and returns it.
    // The answer is truncated to 500 characters because the model does not
    // guarantee the limit and the review column is a VARCHAR(500).
    // Returns null when the generation fails for any reason.
    public String generateReview(String title) {
        try {
            var review = chatClient
                    .prompt()
                    .user(PROMPT_TEMPLATE.formatted(title))
                    .call()
                    .content();

            if (review == null) {
                return null;
            }

            var trimmedReview = review.trim();

            if (trimmedReview.length() > MAX_REVIEW_LENGTH) {
                return trimmedReview.substring(0, MAX_REVIEW_LENGTH);
            }

            return trimmedReview;
        } catch (Exception e) {
            // This is only a placeholder: here would fit proper error handling,
            // sending the failure to an error queue, a retry policy or a circuit breaker.
            System.out.println("This error needs to be handled: " + e.getMessage());
            return null;
        }
    }
}
