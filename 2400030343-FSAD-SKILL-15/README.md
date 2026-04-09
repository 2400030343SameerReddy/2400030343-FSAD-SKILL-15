JWT Authentication & Role-Based Authorization (Spring Boot)

Endpoints:
POST /login → returns JWT
GET /admin/add → ADMIN only
GET /admin/delete → ADMIN only
GET /employee/profile → EMPLOYEE only

Use Authorization: Bearer <token>
