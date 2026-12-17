# ticket module
  A ticket represents a customer's problem or support request.
  
## entity - schema
  - for now let's start with these fields for the table
     1. long id;
     2. String title;
     3. String description;
     4. String status; - new(default),in progress,resolved,closed
     5. String priority;
     6. Timestamp created_at;
     7. Timestamp updated_at;
     8. long created_by;

## repo - handles database operations
  - create ticket: saves ticket in database
  - get all ticket
  - get ticket by id
  - get ticket by status
  - delete ticket
  - check if ticket exists

## service

## controller
