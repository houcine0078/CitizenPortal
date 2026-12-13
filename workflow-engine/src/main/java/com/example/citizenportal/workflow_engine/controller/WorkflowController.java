package com.example.citizenportal.workflow_engine.controller;

import io.camunda.zeebe.client.ZeebeClient;
import io.camunda.zeebe.client.api.response.ProcessInstanceEvent;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/workflows")
public class WorkflowController {

    private final ZeebeClient zeebeClient;

    public WorkflowController(ZeebeClient zeebeClient) {
        this.zeebeClient = zeebeClient;
    }

    @PostMapping("/start")
    public Map<String, Object> startWorkflow(@RequestBody Map<String, Object> payload) {
        String cin = String.valueOf(payload.get("cin"));

        ProcessInstanceEvent event = zeebeClient.newCreateInstanceCommand()
                .bpmnProcessId("certificate-of-residence")
                .latestVersion()
                .variables(Map.of("cin", cin))
                .send()
                .join();

        return Map.of(
                "processInstanceKey", event.getProcessInstanceKey(),
                "bpmnProcessId", event.getBpmnProcessId(),
                "version", event.getVersion(),
                "cin", cin
        );
    }
}