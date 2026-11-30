# Finora database design

## Entity relationship diagram

```mermaid
erDiagram
    USERS ||--o{ TRANSACTIONS : records
    USERS ||--o{ BUDGETS : sets
    USERS ||--o{ GOALS : tracks
    USERS {
        int id PK
        varchar name
        varchar email UK
        varchar password "BCrypt hash"
        varchar role
        varchar status
        timestamp created_at
    }
    TRANSACTIONS {
        int id PK
        int user_id FK
        varchar category
        decimal amount
        date transaction_date
        varchar description
    }
    BUDGETS {
        int id PK
        int user_id FK
        varchar category
        decimal amount
        varchar duration
    }
    GOALS {
        int id PK
        int user_id FK
        varchar description
        decimal target_amount
        decimal saved_amount
        date deadline
    }
    SECURITY_SETTINGS {
        int id PK
        boolean encryption_enabled
        boolean access_control_enabled
        boolean login_security_enabled
    }
    SYSTEM_SETTINGS {
        int id PK
        varchar application_name
        varchar currency
        boolean notifications_enabled
    }
```

## Relationship notes

- One user can own many transactions, budgets, and savings goals.
- Each transaction, budget, and goal references its owner through `user_id`.
- The foreign keys cascade deletes when a user is removed.
- Currency columns use MySQL `DECIMAL(12,2)` and Java `BigDecimal`.
- `security_settings` and `system_settings` are configuration scaffolds; the encryption flag does not encrypt database contents.
