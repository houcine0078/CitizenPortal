package com.example.citizenportal.citizen_identity_service;

import io.camunda.zeebe.client.api.response.ActivatedJob;
import io.camunda.zeebe.spring.client.annotation.JobWorker;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class IdentityVerificationWorker {

    // "verify-identity" MUST match the Task Definition Type you set in the Camunda Modeler
    @JobWorker(type = "verify-identity")
    public Map<String, Object> verifyIdentityData(final ActivatedJob job) {
        System.out.println("=== [Citizen Identity Service] Executing Worker ===");
        System.out.println("Processing Job Key: " + job.getKey());

        // Read the cinNumber variable sent when the process was started via REST
        String cinNumber = (String) job.getVariablesAsMap().get("cinNumber");
        System.out.println("Received CIN for verification: " + cinNumber);

        // Simple validation logic (e.g., CIN starting with 'A' passes, others fail)
        boolean isVerified = cinNumber != null && cinNumber.toUpperCase().startsWith("A");
        System.out.println("Verification outcome: " + (isVerified ? "APPROVED" : "REJECTED"));

        // Return the variable back to the Camunda engine to evaluate the "Records Clear?" Gateway
        return Map.of("identityVerified", isVerified);
    }
}