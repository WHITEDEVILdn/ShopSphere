# Database design

```mermaid
erDiagram
  categories ||--o{ products : contains
  users ||--o{ cart_items : has
  users ||--o{ wishlist_items : saves
  users ||--o{ orders : places
  users ||--o{ reviews : writes
  products ||--o{ cart_items : in
  products ||--o{ wishlist_items : in
  products ||--o{ order_items : sold_as
  products ||--o{ reviews : receives
  orders ||--|{ order_items : includes
```

| Table | Purpose |
|---|---|
| users | Customers and admins, with BCrypt password hashes |
| categories | Product groups; one category has many products |
| products | Catalogue and stock; `version` blocks conflicting updates |
| cart_items | One row per user and product in a cart |
| wishlist_items | One row per saved product |
| orders | Totals, status and a shipping snapshot |
| order_items | Name and price as they were at purchase |
| reviews | One review per user per product |
| coupons | Discount rules; orders keep a copy of the code |
