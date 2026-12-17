# AutoLoc — Spring Security Notes

## 1. Route authorization rules

| Endpoint | Access | Expected result |
|---|---|---|
| `/api/public/**` | Public | 200 |
| `/api/admin/**` | ADMIN only | 403 for USER |
| `/api/**` | USER or ADMIN | 401 if unauthenticated |

## 2. In-memory users

Two users are configured for classroom practice:

- **student** — role `USER`
- **admin** — role `ADMIN`

## 3. Password encoding

Passwords are encoded using `BCryptPasswordEncoder`.

BCrypt hashes passwords instead of storing them as plain text.

## 4. In-memory authentication limitations

In-memory users are suitable for local classroom practice.

For a production application, users and roles should be stored in a database such as MySQL.

Real credentials must never be committed to Git.