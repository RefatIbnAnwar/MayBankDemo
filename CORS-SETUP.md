# CORS Configuration & API Integration Guide

## Overview

CORS (Cross-Origin Resource Sharing) has been configured to allow the React frontend (running on `localhost:3000`) to communicate with the Spring Boot backend API (running on `localhost:8080`).

## CORS Configuration Added

### 1. Java Configuration Class - `CorsConfig.java`
Located at: `src/main/java/com/maybank/demo/config/CorsConfig.java`

```java
@Configuration
public class CorsConfig {
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        // Configures CORS for all endpoints
        // Allows: localhost:3000, localhost:3001, 127.0.0.1:3000, 127.0.0.1:3001
        // Methods: GET, POST, PUT, DELETE, OPTIONS
        // Headers: Content-Type, Authorization, Accept, Origin, X-Requested-With
        // Credentials: true (allows cookies/auth headers)
        // Max age: 3600 seconds (1 hour)
    }
}
```

### 2. Filter Implementation - `SimpleCorsFilter.java`
Located at: `src/main/java/com/maybank/demo/config/SimpleCorsFilter.java`

```java
@Component
public class SimpleCorsFilter extends OncePerRequestFilter {
    // Adds CORS headers to all responses
    // Handles preflight OPTIONS requests
    // Validates origin before allowing requests
}
```

### 3. Application Configuration - `application.yml`
Located at: `src/main/resources/application.yml`

```yaml
spring:
  web:
    cors:
      allowed-origins: "http://localhost:3000,http://localhost:3001,http://127.0.0.1:3000,http://127.0.0.1:3001"
      allowed-methods: "GET,POST,PUT,DELETE,OPTIONS"
      allowed-headers: "Content-Type,Authorization,Accept,Origin,X-Requested-With"
      allow-credentials: true
      max-age: 3600
```

## How It Works

### CORS Flow for API Calls

1. **Browser makes request from React (localhost:3000)**
   ```
   Request to: http://localhost:8080/api/accounts
   Origin header: http://localhost:3000
   ```

2. **Spring Boot receives request**
   - Checks if Origin is in allowed list
   - If yes, adds CORS headers to response

3. **Browser receives response with CORS headers**
   ```
   Access-Control-Allow-Origin: http://localhost:3000
   Access-Control-Allow-Methods: GET, POST, PUT, DELETE, OPTIONS
   Access-Control-Allow-Credentials: true
   ```

4. **Browser allows the response** and React app can use the data

### Preflight Requests

For complex requests (PUT, DELETE, custom headers), browsers send an **OPTIONS** preflight request first:

```
OPTIONS /api/accounts/123 HTTP/1.1
Origin: http://localhost:3000
Access-Control-Request-Method: DELETE
Access-Control-Request-Headers: content-type
```

The SimpleCorsFilter handles this by:
- Responding with status 200
- Including appropriate CORS headers
- Not forwarding to actual endpoint

## Allowed Origins

The following origins are whitelisted:

| Origin | Purpose |
|---|---|
| `http://localhost:3000` | React development server (standard) |
| `http://localhost:3001` | React development server (alternate port) |
| `http://127.0.0.1:3000` | React development server (IP version) |
| `http://127.0.0.1:3001` | React development server (IP version, alternate) |

### To Add More Origins

1. Add to `application.yml`:
```yaml
spring:
  web:
    cors:
      allowed-origins: "http://localhost:3000,http://example.com,https://app.example.com"
```

2. Update `SimpleCorsFilter.java`:
```java
private boolean isOriginAllowed(String origin) {
    return origin.contains("localhost:3000") ||
           origin.contains("example.com");
}
```

## Testing CORS

### From Browser Developer Tools

1. Open React app: http://localhost:3000
2. Open DevTools (F12)
3. Go to Network tab
4. Perform an action that calls the API
5. Look for the request and check Response Headers:
   - `Access-Control-Allow-Origin: http://localhost:3000` ✅

### Using cURL

```bash
# Test with Origin header
curl -i -X GET http://localhost:8080/api/accounts \
  -H "Origin: http://localhost:3000"

# Should see CORS headers in response:
# Access-Control-Allow-Origin: http://localhost:3000
# Access-Control-Allow-Methods: GET, POST, PUT, DELETE, OPTIONS
```

### Using PowerShell

```powershell
$response = Invoke-WebRequest -Uri http://localhost:8080/api/accounts `
  -Headers @{"Origin"="http://localhost:3000"} `
  -UseBasicParsing

# Check headers
$response.Headers['Access-Control-Allow-Origin']
```

## Allowed HTTP Methods

| Method | Purpose | Example |
|---|---|---|
| **GET** | Retrieve accounts | `GET /api/accounts` |
| **POST** | Create account | `POST /api/accounts` |
| **PUT** | Update account | `PUT /api/accounts/{id}` |
| **DELETE** | Delete account | `DELETE /api/accounts/{id}` |
| **OPTIONS** | Preflight requests | Browser sends automatically |

## Allowed Headers

| Header | Purpose |
|---|---|
| `Content-Type` | JSON payload type |
| `Authorization` | Auth tokens (future use) |
| `Accept` | Acceptable response format |
| `Origin` | Requesting origin (browser) |
| `X-Requested-With` | Custom headers |

## Security Considerations

### Current Configuration (Development)

✅ **Allows** React frontend to call API
✅ **Allows credentials** (for future auth)
✅ **Specific origins** (not wildcard `*`)
⚠️ **Note**: Only for development/localhost

### For Production

Before deploying to production:

1. **Remove H2 Dialect** from application.yml
2. **Update allowed origins** to production domains
3. **Use HTTPS** (not HTTP)
4. **Set allow-credentials** to false if not needed
5. **Implement authentication** (JWT/OAuth2)
6. **Use environment variables** for origins

Example production config:
```yaml
spring:
  web:
    cors:
      allowed-origins: "https://app.example.com,https://www.example.com"
      allowed-methods: "GET,POST,PUT,DELETE,OPTIONS"
      allow-credentials: false
      max-age: 86400
```

## Troubleshooting

### Issue: CORS errors in browser console

**Error**: `Access to XMLHttpRequest at 'http://localhost:8080/api/accounts' from origin 'http://localhost:3000' has been blocked by CORS policy`

**Solution**:
1. Ensure Spring Boot API is running on port 8080
2. Verify origin is in allowed list
3. Check browser Network tab - should see CORS headers
4. Restart both servers

### Issue: Request works with cURL but not React

**Cause**: Browser enforces CORS stricter than cURL

**Solution**:
1. Check that origin in request matches allowed-origins
2. For fetch/axios, ensure origin header is being sent
3. Verify API responds with correct CORS headers

### Issue: DELETE/PUT requests fail with 403

**Cause**: Missing preflight response handling

**Solution**:
1. Verify `SimpleCorsFilter` is loaded
2. Check filter logs for errors
3. Ensure OPTIONS method in allowed-methods
4. Test with OPTIONS request first

### Issue: Credentials not being sent

**Cause**: CORS credentials setting issue

**Solution**:
1. In React, add to fetch/axios:
```javascript
// Fetch
fetch(url, { credentials: 'include' })

// Axios
axios.defaults.withCredentials = true;
```

2. Verify API has `allow-credentials: true`

## API Endpoints with CORS

All endpoints are CORS-enabled:

```
GET    http://localhost:8080/api/accounts
GET    http://localhost:8080/api/accounts/{id}
POST   http://localhost:8080/api/accounts
PUT    http://localhost:8080/api/accounts/{id}
DELETE http://localhost:8080/api/accounts/{id}

GET    http://localhost:8080/api/accounts/{id}/transactions
POST   http://localhost:8080/api/transactions

GET    http://localhost:8080/health
GET    http://localhost:8080/h2-console
```

## Verification Checklist

After setup, verify:

- [ ] Spring Boot API running on port 8080
- [ ] React app running on port 3000
- [ ] No CORS errors in browser console
- [ ] API requests complete successfully
- [ ] Response headers include `Access-Control-Allow-Origin`
- [ ] Can create accounts
- [ ] Can edit accounts
- [ ] Can delete accounts
- [ ] Can view account list

## Files Modified

| File | Purpose |
|---|---|
| `src/main/java/com/maybank/demo/config/CorsConfig.java` | CORS Java configuration |
| `src/main/java/com/maybank/demo/config/SimpleCorsFilter.java` | CORS filter implementation |
| `src/main/resources/application.yml` | CORS YAML configuration |
| `pom.xml` | No changes needed (Spring Boot includes CORS) |

## Next Steps

1. **Start Spring Boot API**: `mvn spring-boot:run`
2. **Start React app**: `npm start`
3. **Open browser**: http://localhost:3000
4. **Test features**: Create, read, update, delete accounts
5. **Check console**: Should see no CORS errors

---

## Summary

✅ **CORS is fully configured**
✅ **React frontend can call Spring Boot backend**
✅ **All HTTP methods supported (GET, POST, PUT, DELETE)**
✅ **Credentials support enabled**
✅ **Security headers included**

Your application is now ready for full frontend-backend integration!
