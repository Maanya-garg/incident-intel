# Day 17 — Registration: layering, DTOs, validation, BCrypt

**Week 3** · **Phase P2: Spring Boot and authentication** · **Blueprint:** Phase 2: Auth

**Planned:** 5 h (Learn 2.5 · Build and test 2 · Document 0.5) 

**Status:** ✅ 

## 🎯 Goal for today
`POST /api/auth/register` creates a user with a hashed password and returns clear errors.

## ❓ Why this matters for the project
This is the first full vertical slice (controller, service, repository, validation, error handling) and the pattern for every later endpoint.

## 📚 Learn first (before you code)
| Topic | Where to learn it | Study this, skip that |
|---|---|---|
| Layering: controller, service, repository; DTO vs entity | Any Spring layered-architecture article (Baeldung 'Spring Boot layered architecture' style) | Rule: never return entities from controllers. |
| Bean Validation: @NotBlank, @Email, @Size | spring.io/guides 'Validating Form Input' | Only the annotations you use. |
| Password hashing: salt, BCrypt, why never plain text | OWASP Password Storage Cheat Sheet (cheatsheetseries.owasp.org) | Read the summary and the BCrypt part. |
| Mockito basics | site.mockito.org and Baeldung 'Mockito tutorial' (intro) | `@Mock`, `when(...).thenReturn(...)`, `verify`. |

## 🔨 Build / do
- [✓] Create `RegisterRequest` and `UserResponse` records. Validate email format and password length (minimum 8, write your choice in the docs).
- [✓] Create `AuthService.register` using a `PasswordEncoder` bean (BCrypt).
- [✓] Return 201 on success. Duplicate email returns 409. Validation errors return 400 with a clear JSON body (use `@RestControllerAdvice`).
- [✓] Make sure passwords never appear in logs.
- [✓] Write a unit test for the service (Mockito) and a controller test (MockMvc).

## 🏁 Definition of done
- [✓] Register works from Swagger/curl
- [✓] Password hash in DB looks like `$2a$...`
- [✓] Tests pass
- [✓] Notes below filled in, work committed and pushed

## 💾 Suggested commit
`feat(backend): register endpoint with validation and bcrypt`

> **Stuck?** Follow the stuck protocol in the roadmap: 30 minutes alone, then write the question, then ask. After 90 minutes, take the workaround, mark it `TODO(day-17)` and move on.

---

# 📝 My notes (fill in at the end of the day)

**Date:** 12-11-26 &nbsp;&nbsp; **Actual hours:**3 &nbsp;&nbsp; **Plan followed?** yes 

### What I learned (explain it as if to a friend, in my own words)
- A request goes through the security filter, then the controller (HTTP), the service (rules) and the repository (database).
- `RegisterRequest` is the input and `UserResponse` is the output. I never return the `User` entity, because it holds the password hash.
- Annotations like `@NotBlank` only run because of `@Valid`, after the object is built. So I trim the email in the record constructor, with a null check.
- `@RestControllerAdvice` turns exceptions into clear JSON: 400 with field errors, and 409 for a duplicate email. It is 409 because the form is valid but the email clashes with an existing user.
- BCrypt adds a random salt to each password, so two equal passwords get different hashes.
- Spring Security turns CSRF protection on by default. I skipped it only for the register path. This is temporary until Day 18.
- Rules I chose: password 8 to 72 characters, email trimmed and saved in lowercase.
- 8 tests for today's code pass: 3 password encoder, 2 service (Mockito), 3 controller (MockMvc).
- I did not read the planned sources. I learned by building with guidance.
  
### What confused me / still unclear
- `FieldError` (one error) and `getFieldErrors()` (the list).
- CSRF, and why the browser sends cookies by itself.
- `when(...).thenReturn(...)`: it only prepares an answer, it does not run anything.
- Not tested yet: the limit is 72 characters, but BCrypt counts bytes, and emoji use more bytes.
  
### What broke and how I fixed it (error message, cause, fix)
- Register returned 401 although the path was open. Cause: `AuthController.java` was empty on disk because I had not saved it, and an empty file still compiles. The missing endpoint went to `/error`, which is locked. Fix: saved the file and restarted the app.
- JUnit and Mockito imports were red. Cause: the test file was in `src/main`. Fix: moved it to `src/test`.
- `mvnw.cmd: command not found`. Cause: Git Bash was open. Fix: used PowerShell.
- `failed to connect to the docker API`. Cause: Docker Desktop was not running. Fix: started it.

### Commits and links
- `feat(backend): register endpoint with validation and bcrypt`

### First step for tomorrow
- Day 18: authentication vs authorization, and the real security filter chain.
