package cpm.bhfl.webhook_solver.service;

import cpm.bhfl.webhook_solver.model.SolutionRequest;
import cpm.bhfl.webhook_solver.model.WebhookRequest;
import cpm.bhfl.webhook_solver.model.WebhookResponse;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WebhookService {

    private final RestTemplate restTemplate;
    private static final String GENERATE_WEBHOOK_URL =
            "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

    public WebhookService() {
        this.restTemplate = new RestTemplate();
    }

    public void executeWorkflow() {
        try {
            System.out.println("Step 1: Generating webhook...");
            WebhookResponse webhookResponse = generateWebhook();

            if (webhookResponse == null || webhookResponse.getWebhook() == null) {
                System.err.println("Failed to generate webhook");
                return;
            }

            System.out.println("Webhook URL: " + webhookResponse.getWebhook());
            System.out.println("Access Token received");

            System.out.println("\nStep 2: Solving SQL problem...");
            String sqlQuery = getSqlSolution("22BCE8393");

            System.out.println("SQL Query prepared:");
            System.out.println(sqlQuery);

            System.out.println("\nStep 3: Submitting solution...");
            submitSolution(webhookResponse.getWebhook(),
                    webhookResponse.getAccessToken(),
                    sqlQuery);

            System.out.println("\nWorkflow completed successfully!");

        } catch (Exception e) {
            System.err.println("Error in workflow: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private WebhookResponse generateWebhook() {
        try {
            WebhookRequest request = new WebhookRequest(
                    "Parth Ankush Lawand",
                    "22BCE8393",
                    "parth.22bce8393@vitapstudent.ac.in"
            );

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<WebhookRequest> entity = new HttpEntity<>(request, headers);

            ResponseEntity<WebhookResponse> response = restTemplate.exchange(
                    GENERATE_WEBHOOK_URL,
                    HttpMethod.POST,
                    entity,
                    WebhookResponse.class
            );

            return response.getBody();

        } catch (Exception e) {
            System.err.println("Error generating webhook: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    private String getSqlSolution(String regNo) {
        String numbersOnly = regNo.replaceAll("[^0-9]", "");

        if (numbersOnly.length() == 0) {
            System.err.println("No numbers found in regNo, defaulting to Question 1");
            return getQuestion1Solution();
        }

        int lastDigit = Character.getNumericValue(numbersOnly.charAt(numbersOnly.length() - 1));

        if (lastDigit % 2 == 1) {
            System.out.println("RegNo ends in ODD digit (" + lastDigit + ") -> Question 1");
            return getQuestion1Solution();
        } else {
            System.out.println("RegNo ends in EVEN digit (" + lastDigit + ") -> Question 2");
            return getQuestion2Solution();
        }
    }

    private String getQuestion1Solution() {
        // Question 1: Highest salaried employee per department (excluding 1st day payments)
        return "SELECT d.DEPARTMENT_NAME, MAX(p.AMOUNT) AS SALARY, " +
                "CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) AS EMPLOYEE_NAME, " +
                "TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) AS AGE " +
                "FROM DEPARTMENT d " +
                "JOIN EMPLOYEE e ON d.DEPARTMENT_ID = e.DEPARTMENT " +
                "JOIN PAYMENTS p ON e.EMP_ID = p.EMP_ID " +
                "WHERE DAY(p.PAYMENT_TIME) != 1 " +
                "GROUP BY d.DEPARTMENT_ID, d.DEPARTMENT_NAME, e.EMP_ID, e.FIRST_NAME, e.LAST_NAME, e.DOB " +
                "HAVING p.AMOUNT = (" +
                "    SELECT MAX(p2.AMOUNT) " +
                "    FROM PAYMENTS p2 " +
                "    JOIN EMPLOYEE e2 ON p2.EMP_ID = e2.EMP_ID " +
                "    WHERE e2.DEPARTMENT = d.DEPARTMENT_ID " +
                "    AND DAY(p2.PAYMENT_TIME) != 1" +
                ") " +
                "ORDER BY d.DEPARTMENT_ID";
    }

    private String getQuestion2Solution() {
        // Question 2: Average age of employees earning >70000 with employee list
        return "SELECT d.DEPARTMENT_NAME, " +
                "AVG(TIMESTAMPDIFF(YEAR, e.DOB, CURDATE())) AS AVERAGE_AGE, " +
                "GROUP_CONCAT(CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) " +
                "ORDER BY e.EMP_ID SEPARATOR ', ') AS EMPLOYEE_LIST " +
                "FROM DEPARTMENT d " +
                "JOIN EMPLOYEE e ON d.DEPARTMENT_ID = e.DEPARTMENT " +
                "JOIN PAYMENTS p ON e.EMP_ID = p.EMP_ID " +
                "WHERE p.AMOUNT > 70000 " +
                "GROUP BY d.DEPARTMENT_ID, d.DEPARTMENT_NAME " +
                "ORDER BY d.DEPARTMENT_ID DESC";
    }

    private void submitSolution(String webhookUrl, String accessToken, String sqlQuery) {
        try {
            SolutionRequest request = new SolutionRequest(sqlQuery);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", accessToken);

            HttpEntity<SolutionRequest> entity = new HttpEntity<>(request, headers);

            ResponseEntity<String> response = restTemplate.exchange(
                    webhookUrl,
                    HttpMethod.POST,
                    entity,
                    String.class
            );

            System.out.println("Response Status: " + response.getStatusCode());
            System.out.println("Response Body: " + response.getBody());

        } catch (Exception e) {
            System.err.println("Error submitting solution: " + e.getMessage());
            e.printStackTrace();
        }
    }
}