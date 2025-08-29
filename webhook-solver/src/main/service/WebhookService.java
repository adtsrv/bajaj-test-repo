package com.example.webhooksolver.service;

import com.example.webhooksolver.model.SolutionRequest;
import com.example.webhooksolver.model.WebhookRequest;
import com.example.webhooksolver.model.WebhookResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WebhookService implements CommandLineRunner {
    
    @Autowired
    private SQLSolverService sqlSolverService;
    
    private final RestTemplate restTemplate = new RestTemplate();
    private static final String GENERATE_WEBHOOK_URL = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
    private static final String SUBMIT_SOLUTION_URL = "https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA";
    
    @Override
    public void run(String... args) throws Exception {
        System.out.println("Starting webhook process...");
        
        try {
            // Step 1: Generate webhook
            WebhookResponse webhookResponse = generateWebhook();
            System.out.println("Webhook generated successfully!");
            System.out.println("Webhook URL: " + webhookResponse.getWebhook());
            System.out.println("Access Token: " + webhookResponse.getAccessToken());
            
            // Step 2: Solve SQL problem
            String regNo = "REG12347"; // Last two digits: 47 (odd)
            String sqlSolution = sqlSolverService.solveSQLProblem(regNo);
            System.out.println("SQL Solution: " + sqlSolution);
            
            // Step 3: Submit solution
            submitSolution(sqlSolution, webhookResponse.getAccessToken());
            System.out.println("Solution submitted successfully!");
            
        } catch (Exception e) {
            System.err.println("Error in webhook process: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private WebhookResponse generateWebhook() {
        WebhookRequest request = new WebhookRequest("John Doe", "REG12347", "john@example.com");
        
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");
        
        HttpEntity<WebhookRequest> entity = new HttpEntity<>(request, headers);
        
        ResponseEntity<WebhookResponse> response = restTemplate.exchange(
            GENERATE_WEBHOOK_URL,
            HttpMethod.POST,
            entity,
            WebhookResponse.class
        );
        
        return response.getBody();
    }
    
    private void submitSolution(String sqlQuery, String accessToken) {
        SolutionRequest request = new SolutionRequest(sqlQuery);
        
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");
        headers.set("Authorization", accessToken);
        
        HttpEntity<SolutionRequest> entity = new HttpEntity<>(request, headers);
        
        ResponseEntity<String> response = restTemplate.exchange(
            SUBMIT_SOLUTION_URL,
            HttpMethod.POST,
            entity,
            String.class
        );
        
        System.out.println("Submission response: " + response.getBody());
    }
}