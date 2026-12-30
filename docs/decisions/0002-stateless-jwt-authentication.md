# 2. Stateless JWT authentication

Date: 2026-12-30
Status: accepted

## Context

The browser frontend calls the Spring Boot API, and every endpoint except health, Swagger and auth must know who the caller is. The API needs a way to recognise a logged-in user on each request.

## Decision

- Login returns a signed JWT with a short expiry. The client sends it in the `Authorization: Bearer` header on every request.
- The server keeps no session (`SessionCreationPolicy.STATELESS`) and sets no session cookie.
- CSRF protection is disabled, because the browser does not send the token automatically, so another website cannot use it.
- Every path is locked by default. Only health, Swagger and `/api/auth/**` are public.
- A request without a valid token gets a 401 JSON response.

## Alternatives considered

- Server sessions with a cookie: logout is simple and immediate, but the server must store sessions and CSRF protection is needed.
- JWT in an httpOnly cookie: JavaScript cannot read the token, but the browser sends it automatically, so CSRF protection is needed again.
- HTTP Basic: simple, but the password travels with every request.

## Consequences

Easier:
- No session storage, and any backend instance can check a token.
- The API works the same way for a browser, curl and tests.

Harder:
- A token cannot easily be cancelled before it expires, so the expiry must be short.
- The signing secret must stay safe. Anyone who has it can create valid tokens.
- The frontend must store the token. If it uses localStorage, an XSS bug could read it. That choice is made on Day 31.