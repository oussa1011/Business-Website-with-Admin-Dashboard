# Nova Digital API

Base URL: `http://localhost:8080/api`

All request and response bodies use JSON. Validation errors return HTTP `400` with a Spring `ProblemDetail` object and a `fields` map. Missing lead IDs return `404`; successful creation returns `201`; successful deletion returns `204`.

## Public endpoints

### Submit a contact inquiry

`POST /contact`

```json
{
  "name": "Alex Morgan",
  "email": "alex@example.com",
  "company": "Northstar Studio",
  "subject": "E-commerce development",
  "message": "We are planning a new online store and would like to discuss the project."
}
```

`name` is required (max 120 characters), `email` must be valid, `company` is optional, `subject` is required (max 180 characters), and `message` must contain 10–4000 characters. A created lead starts in `NEW` status. The response includes the generated ID, status, and UTC timestamps.

### Admin login

`POST /auth/login`

```json
{"email":"admin@example.com","password":"your-configured-password"}
```

Returns `200` and `{ "token": "…", "email": "…", "expiresIn": 3600 }`. Invalid credentials return `401`. Send the token as `Authorization: Bearer <token>` on every admin endpoint. The token lifetime is controlled by `JWT_EXPIRATION_MS`.

## Protected admin endpoints

- `GET /admin/dashboard/summary` returns counts for `total`, `new`, `contacted`, `inProgress`, and `closed`.
- `GET /admin/leads?page=0&size=10` returns a Spring page of lead DTOs. Optional `status` values are `NEW`, `CONTACTED`, `IN_PROGRESS`, and `CLOSED`. Optional `search` matches name, email, company, or subject. Page size is limited to 100.
- `GET /admin/leads/{id}` returns one lead DTO.
- `PATCH /admin/leads/{id}/status` accepts `{ "status": "CONTACTED" }`.
- `DELETE /admin/leads/{id}` deletes a lead and returns `204`.

Admin routes require a valid signed JWT. Database entities and password hashes are never returned by the API.
