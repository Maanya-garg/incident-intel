# Day 18 — Spring Security 1: authentication vs authorization, filter chain

**Week 3** · **Phase P2: Spring Boot and authentication** · **Blueprint:** Phase 2: Auth

**Planned:** 5 h (Learn 3 · Build and test 1.5 · Document 0.5) · 

**Status:** ✅ 

## 🎯 Goal for today
The API is locked down by default: only health, Swagger and auth endpoints are public, and unauthenticated calls get 401 JSON.

## ❓ Why this matters for the project
You cannot protect uploads, incidents or analyses until you understand how Spring Security sits in front of every request.

## 📚 Learn first (before you code)
| Topic | Where to learn it | Study this, skip that |
|---|---|---|
| Authentication vs authorization; stateless tokens vs sessions | jwt.io 'Introduction to JSON Web Tokens' and the Spring Security reference, 'Architecture' page | Read concepts only. Do not read the full reference. |
| SecurityFilterChain, SecurityContext, CORS and CSRF (and why CSRF is off for stateless token APIs) | Spring Security reference: Servlet Applications, Architecture, CSRF page | Be careful: many blog tutorials use removed APIs (for example `WebSecurityConfigurerAdapter`). Prefer the official reference for your version. |

## 🔨 Build / do
- [✓] Add a `SecurityConfig` with a `SecurityFilterChain` bean: permit `/api/auth/**`, `/api/health`, Swagger paths; everything else authenticated; stateless sessions.
- [✓] Return a JSON 401 (not an HTML page) for unauthenticated requests.
- [✓] Test with curl: no token gives 401, `/api/health` gives 200.
- [✓] Write ADR 0002: 'Stateless JWT authentication' (one page: decision, alternatives, consequences).

## ✅ Check yourself (answer in your own words in the notes below)
1. What is the difference between authentication and authorization?
2. What is a filter chain and where does your JWT check go in it?
3. Why is CSRF protection usually disabled for a token-in-header API, and what is the trade-off?

## 🏁 Definition of done
- [✓] Protected endpoints return 401 without a token
- [✓] ADR 0002 committed
- [✓] Notes below filled in, work committed and pushed

## 💾 Suggested commit
`feat(backend): security filter chain with stateless config`

> **Stuck?** Follow the stuck protocol in the roadmap: 30 minutes alone, then write the question, then ask. After 90 minutes, take the workaround, mark it `TODO(day-18)` and move on.

---

# 📝 My notes (fill in at the end of the day)

**Date:** &nbsp;&nbsp; **Actual hours:*1.5* &nbsp;&nbsp; **Plan followed?** yes 

### What I learned (explain it as if to a friend, in my own words)
- Security filters run before the controller. A locked path returns 401 even if the endpoint does not exist.
- `SecurityConfig` is the rule book: no session, public paths first, then `anyRequest().authenticated()` for everything else.
- `STATELESS` means the server does not remember the user, so there is no `JSESSIONID` cookie.
- 401 means "log in first". 403 means "you are logged in, but not allowed".
- An `AuthenticationEntryPoint` decides what a caller without a login gets. Mine returns a short JSON 401.
- Spring checks security again when it forwards an error to `/error`, so that step needs its own rule.

### What confused me / still unclear
- Why I needed the entry point when the path was already blocked. The block was right, but the answer (403) was misleading.
- How the `SecurityConfig` rules fit together.

### What broke and how I fixed it (error message, cause, fix)
- After removing HTTP Basic, a locked path returned 403. Cause: no entry point was set. Fix: added `JsonAuthenticationEntryPoint`.
- A missing endpoint under `/api/auth/**` returned 401 instead of 404. Cause: the forward to `/error` was locked. Fix: permitted the `ERROR` dispatch only.

### Answers to the check questions
1. Authentication is who you are. Authorization is what you may do.
2. A filter chain is a line of checks before the controller. The JWT check must run before the authorization check.
3. The browser does not send a header token by itself, so CSRF does not apply. The trade-off is token storage: in localStorage, an XSS bug could read it.

### Commits and links
- `feat(backend): security filter chain with stateless config`

### First step for tomorrow

- Day 19: JWT login and the request filter.