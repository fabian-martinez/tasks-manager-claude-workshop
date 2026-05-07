package com.workshop.taskmanager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * Task Manager API - Main Application Class
 *
 * Demo application for Claude Code Workshop
 * This application demonstrates the complete Claude Code workflow
 * for implementing new features and managing existing code.
 *
 * Features implemented:
 * - User management
 * - Task management with status tracking
 * - Project organization
 * - Comment system
 * - Basic REST APIs
 *
 * Features pending (for workshop):
 * - Advanced task filtering (Story 1)
 * - Email notifications (Story 2)
 * - Reporting system (Story 3)
 * - JWT Authentication (Story 4)
 * - Audit logging (Story 5)
 *
 * @author Claude Code Workshop
 * @version 1.0.0
 */
@SpringBootApplication
@EnableJpaRepositories
@EnableTransactionManagement
public class TaskManagerApplication {

    private static final Logger log = LoggerFactory.getLogger(TaskManagerApplication.class);

    public static void main(String[] args) {
        log.info("🚀 Starting Task Manager API...");
        log.info("📋 Claude Code Workshop Demo Application");
        log.info("🌐 Server will be available at: http://localhost:8080");
        log.info("🗄️ H2 Database Console: http://localhost:8080/h2-console");
        log.info("📊 Health Check: http://localhost:8080/actuator/health");
        log.info("───────────────────────────────────────────────────");

        SpringApplication.run(TaskManagerApplication.class, args);

        log.info("✅ Task Manager API started successfully!");
        log.info("📚 API Endpoints:");
        log.info("   GET    /api/users           - List all users");
        log.info("   POST   /api/users           - Create user");
        log.info("   GET    /api/tasks           - List all tasks");
        log.info("   POST   /api/tasks           - Create task");
        log.info("   GET    /api/projects        - List all projects");
        log.info("   POST   /api/projects        - Create project");
        log.info("───────────────────────────────────────────────────");
    }
}