# Schemat bazy danych

Plik generują reguły projektu (panel Maven → Lifecycle → verify). Nie edytujcie go ręcznie.

Tabele: 6 · kolumny: 35 · relacje: 4 × @ManyToOne, 1 × @OneToMany, 1 × @OneToOne, 0 × @ManyToMany

| Tabela | Encja | Kolumny | Klucze obce |
|---|---|---|---|
| invoice | Invoice | 5 | order_header_id |
| order_header | OrderHeader | 8 | user_account_id |
| order_line | OrderLine | 7 | order_header_id, product_id |
| product | Product | 5 | — |
| stock | Stock | 5 | product_id |
| user_account | UserAccount | 5 | — |

```mermaid
erDiagram
    invoice {
        Long id PK
        String invoice_number
        LocalDate issue_date
        Long order_header_id FK
        BigDecimal total_amount
    }
    order_header {
        Long id PK
        String city
        LocalDate order_date
        String postal_code
        LocalDate requested_delivery_date
        OrderStatus status
        String street
        Long user_account_id FK
    }
    order_line {
        Long id PK
        String comment
        int discount_pct
        Long order_header_id FK
        BigDecimal price
        Long product_id FK
        int quantity
    }
    product {
        Long id PK
        String description
        String name
        ProductSize product_size
        BigDecimal standard_price
    }
    stock {
        Long id PK
        String location
        Long product_id FK
        int quantity
        LocalDateTime updated_at
    }
    user_account {
        Long id PK
        LocalDateTime created_at
        String display_name
        String email
        AccountRole role
    }
    order_header |o--o| invoice : "order_header_id"
    order_header ||--o{ order_line : "order_header_id"
    product ||--o{ order_line : "product_id"
    product ||--o{ stock : "product_id"
    user_account ||--o{ order_header : "user_account_id"
```
