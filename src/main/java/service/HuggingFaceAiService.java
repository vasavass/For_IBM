package service;

import dto.ai.AiTicketResultDTO;
import dto.ai.ChatMessageDTO;
import dto.ai.HfOpenAiRequestDTO;
import dto.ai.HfOpenAiResponseDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

@Service
public class HuggingFaceAiService {
    @Value("${huggingface.api.url}")
    private String apiUrl;
    @Value("${huggingface.api.key}")
    private String apiKey;
    private final RestClient restClient;
    private final ObjectMapper objectMapper;
    public HuggingFaceAiService() {
        this.objectMapper = new ObjectMapper();
        this.restClient = RestClient.create();
    }
    private String buildPrompt(String commentText) {

        return "You are an AI support triage system. Analyze the following user comment. "
                + "Determine if it is a support ticket. "
                + "Respond ONLY with a valid JSON object. No explanations, no markdown tags. "
                + "The JSON must have these exact fields: "
                + "'isTicket' (boolean), "
                + "'title' (string, short), "
                + "'category' (string, choose exactly one: BUG, FEATURE, BILLING, ACCOUNT, OTHER), "
                + "'priority' (string, choose exactly one: LOW, MEDIUM, HIGH), "
                + "'summary' (string, brief explanation). "
                + "Comment: " + commentText;
    }
    public AiTicketResultDTO analyzeComment(String commentText) {
        try {
            String prompt = buildPrompt(commentText);

            HfOpenAiRequestDTO request = new HfOpenAiRequestDTO();
            request.setModel("Qwen/Qwen2.5-7B-Instruct");

            ChatMessageDTO message = new ChatMessageDTO();
            message.setRole("user");
            message.setContent(prompt);

            request.setMessages(List.of(message));


            HfOpenAiResponseDTO response = restClient.post()
                    .uri(apiUrl)
                    .header("Authorization", "Bearer " + apiKey)
                    .body(request)
                    .retrieve()
                    .body(HfOpenAiResponseDTO.class);

            String generatedText = response
                    .getChoices()
                    .get(0)
                    .getMessage()
                    .getContent();

            System.out.println("GeneratedText = " + generatedText);

            String cleanJson = extractJson(generatedText);


            return objectMapper.readValue(cleanJson, AiTicketResultDTO.class);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to analyze comment", e);
        }
    }

    private String extractJson(String responseText) {
        int startIndex = responseText.indexOf('{');
        int endIndex = responseText.lastIndexOf('}');

        if (startIndex != -1 && endIndex != -1 && startIndex < endIndex) {
            return responseText.substring(startIndex, endIndex + 1);
        }
        throw new RuntimeException("JSON not found in AI response: " + responseText);
    }


}
