# AI SupportDesk

## What it is

AI SupportDesk is an AI-powered customer support and ticket management system. Customers can submit support tickets, while support agents manage and respond to them. Google Gemini helps classify tickets by category and urgency, route them to the right team, and suggest replies. A human agent reviews and approves responses.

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
