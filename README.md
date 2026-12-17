# AI Customer Support & Ticket Management System

## Overview

An AI-powered customer support platform that allows customers to report problems, track support requests, and receive assistance. Support agents can manage tickets and use AI-powered tools to improve the support process.

## Core Modules

### 1. Ticket Management
- Create and manage support tickets.
- Track ticket status.
- Manage the lifecycle of customer support requests.

### 2. User Management
- Manage customer and support accounts.
- Support different user roles:
  - **Customer:** Creates tickets and seeks help.
  - **Support Agent:** Handles and resolves tickets.
  - **Admin:** Manages the application and users.
- Associate tickets with their creators and assigned users.

### 3. AI Assistant
- Analyse customer support requests.
- Identify and categorize problems.
- Suggest relevant solutions.
- Assist support agents with responses and summaries.

### 4. Knowledge Base
- Store FAQs, troubleshooting guides, and solutions.
- Allow customers to find answers to common problems.
- Provide AI with relevant information for generating solutions.

## Application Workflow

1. Customer creates a support ticket.
2. Ticket is assigned by an admin or picked up by a support agent.
3. AI analyses the reported problem.
4. AI searches the Knowledge Base for relevant information.
5. Support agents review the ticket and AI suggestions.
6. Support agent works on resolving the problem.
7. Ticket status is updated until the request is closed.

## Project Goal

Build a practical customer support platform while exploring backend development, database relationships, AI integration, security, and software architecture.

## Simple structure

```text
AI-SupportDesk/
├── frontend/                 # OWL user interface
└── backend/                  # Java Spring Boot REST API
    └── src/main/java/
        └── modules/
            ├── auth/         # Login and user authentication
            ├── tickets/      # Create and manage support tickets
            ├── ai/           # Gemini API integration
            ├── notifications/
            └── analytics/
```

## Main technologies

- Frontend: Odoo OWL
- Backend: Java 21, Spring Boot 3
- Database: PostgreSQL
- Security: Spring Security, JWT
- AI: Google Gemini API
- Testing: JUnit 5, Mockito, Testcontainers
- Deployment: Docker, AWS

## Git Branching Strategy

Use two permanent branches and temporary feature branches.

### Branch Structure

```text
main
└── develop
    ├── feature/auth
    ├── feature/ai-integration
    ├── feature/ticket-management
    └── feature/notifications

## Development Scope

### Version 1
- User management and roles.
- Ticket creation and management.
- Ticket assignment.
- Ticket status tracking.
- Basic AI assistance.
- Knowledge Base integration.

### Version 2
- Ticket conversations and replies.
- File attachments.
- Ticket priority and categories.
- Ticket activity history.
- Advanced AI assistance.
