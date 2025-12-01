package cpm.bhfl.webhook_solver.config;

import cpm.bhfl.webhook_solver.service.WebhookService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private final WebhookService webhookService;

    public StartupRunner(WebhookService webhookService) {
        this.webhookService = webhookService;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=================================================");
        System.out.println("Starting Webhook Solver Application");
        System.out.println("=================================================\n");

        webhookService.executeWorkflow();
    }
}