package travel.winwin.auth_api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import travel.winwin.auth_api.model.ProcessingLog;
import travel.winwin.auth_api.repository.ProcessingLogRepository;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProcessService {

    private final RestClient restClient;
    private final ProcessingLogRepository logRepository;

    @Value("${internal.service-b.url}")
    private String serviceBUrl;

    @Value("${internal.service-b.token}")
    private String internalToken;

    public String processText(String text, UUID userId) {
        Map<String, String> response = restClient.post()
                .uri(serviceBUrl)
                .header("X-Internal-Token", internalToken)
                .body(Map.of("text", text))
                .retrieve()
                .body(new ParameterizedTypeReference<Map<String, String>>() {});

        String result = (response != null) ? response.get("result") : "ERROR";

        ProcessingLog log = ProcessingLog.builder()
                .userId(userId)
                .inputText(text)
                .outputText(result)
                .createdAt(LocalDateTime.now())
                .build();

        logRepository.save(log);

        return result;
    }
}