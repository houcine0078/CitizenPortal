package com.example.citizenportal.workflow_engine.worker;

import io.camunda.zeebe.spring.client.annotation.JobWorker;
import io.camunda.zeebe.spring.client.annotation.Variable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class IdentityCheckWorker {

    private final RestTemplate restTemplate;

    public IdentityCheckWorker(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @JobWorker(type = "verify-identity")
    public Map verifyIdentity(@Variable String cin) {
        String url = "http://citizen-identity-service/api/citizens/" + cin + "/verify";
        try {
            Map response = restTemplate.getForObject(url, Map.class);
            boolean isVerified = response != null && Boolean.TRUE.equals(response.get("verified"));
            return Map.of(
                    "identityVerified", isVerified,
                    "fullName", response != null ? response.getOrDefault("fullName", "") : "",
                    "address", response != null ? response.getOrDefault("address", "") : "",
                    "city", response != null ? response.getOrDefault("city", "") : ""
            );
        } catch (HttpClientErrorException.NotFound ex) {
            return Map.of(
                    "identityVerified", false,
                    "rejectionReason", "CIN not found in citizen-identity-service"
            );
        }
    }
}