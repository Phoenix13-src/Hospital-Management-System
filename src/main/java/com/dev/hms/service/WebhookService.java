package com.dev.hms.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class WebhookService {
    private final RestClient restClient;
    public WebhookService(RestClient restClient) {
        this.restClient = restClient;
    }
    public void sendWebhook(String url, Map<String, Object> payload) {
        restClient.post()
                .uri(url)
                .body(payload)
                .retrieve()
                .toBodilessEntity();
    }
}
