# API (reviews, wishlist, recommendations, coupon and dashboard endpoints are not built yet)

Access: P = public, C = signed-in customer, A = admin. POST, PUT, PATCH and DELETE need a CSRF token.

| Method and path | Access |
|---|---|
| GET /api/auth/csrf | P |
| POST /api/auth/register, /api/auth/login | P |
| POST /api/auth/logout | C, A |
| GET, PUT /api/profile | C, A |
| GET /api/categories | P |
| GET /api/products?search&categoryId&minPrice&maxPrice&sort&page | P |
| GET /api/products/{id}, /api/products/{id}/reviews | P |
| POST /api/products/{id}/reviews | C |
| GET /api/products/featured, /best-sellers, /recommended | P |
| GET, POST /api/cart; PUT, DELETE /api/cart/{productId} | C |
| GET /api/wishlist; POST, DELETE /api/wishlist/{productId} | C |
| POST /api/wishlist/{productId}/move-to-cart | C |
| POST /api/coupons/validate | C |
| GET, POST /api/orders | C |
| GET /api/orders/{reference} | C (own only) |
| POST /api/orders/{reference}/cancel | C (own only) |
| GET /api/admin/dashboard | A |
| GET, POST /api/admin/products; PUT, DELETE (deactivate) /{id} | A |
| GET, POST /api/admin/categories; PUT, DELETE (deactivate) /{id} | A |
| GET /api/admin/orders, /{reference}; PATCH /{reference}/status | A |
| GET /api/admin/customers, /{id}/orders | A |
| GET, POST /api/admin/coupons; PUT /{id} | A |
