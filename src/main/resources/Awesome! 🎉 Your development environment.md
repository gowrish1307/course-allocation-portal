Awesome! 🎉 Your development environment is ready.

Now we'll start **Phase 1: Backend Setup + Authentication + Course Management**.

## What we're building in this phase

By the end of this phase, you'll have:

✅ Spring Boot project running

✅ PostgreSQL connected

✅ Student/Admin authentication using JWT

✅ Course CRUD APIs

✅ Tested APIs using Postman

---

# Step 1: Create the Spring Boot Project

Go to:

**[Spring Initializr](https://start.spring.io?utm_source=chatgpt.com)**

Use these settings:

| Setting     | Value              |
| ----------- | ------------------ |
| Project     | Maven              |
| Language    | Java               |
| Spring Boot | 3.5.x              |
| Group       | `com.gowrish`      |
| Artifact    | `courseallocation` |
| Name        | `courseallocation` |
| Packaging   | Jar                |
| Java        | 21                 |

Add Dependencies:

* Spring Web
* Spring Security
* Spring Data JPA
* PostgreSQL Driver
* Validation
* Lombok

Click **Generate**.

Extract the ZIP.

Open it in VS Code:

```powershell
code courseallocation
```

---

# Step 2: Update `pom.xml`

Add JWT dependencies inside `<dependencies>`:

```xml
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-api</artifactId>
    <version>0.12.6</version>
</dependency>

<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-impl</artifactId>
    <version>0.12.6</version>
    <scope>runtime</scope>
</dependency>

<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-jackson</artifactId>
    <version>0.12.6</version>
    <scope>runtime</scope>
</dependency>
```

Then reload Maven:

```powershell
mvn clean install
```

---

# Step 3: Create Project Structure

Inside:

```text
src/main/java/com/gowrish/courseallocation
```

Create:

```text
config/
controller/
dto/
entity/
repository/
security/
service/
util/
```

---

# Step 4: Configure PostgreSQL

Open:

```text
src/main/resources/application.yml
```

Add:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/course_allocation
    username: postgres
    password: postgres

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true

jwt:
  secret: ThisIsMySuperSecretKeyForCourseAllocationPortal123456
  expiration: 86400000
```

---

# Step 5: Create User Entity

Create:

```java
entity/User.java
```

```java
package com.gowrish.courseallocation.entity;

public enum Role {
    STUDENT,
    ADMIN
}
```

```java
package com.gowrish.courseallocation.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(unique=true)
    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;
}
```

---

# Step 6: Course Entity

Create:

```java
entity/Course.java
```

```java
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String code;

    private String title;

    private Integer credits;

    private Integer capacity;
}
```

---

# Step 7: Create Repositories

```java
@Repository
public interface UserRepository extends JpaRepository<User,String> {

    Optional<User> findByEmail(String email);
}
```

---

```java
@Repository
public interface CourseRepository
extends JpaRepository<Course,String> {
}
```

---

# Step 8: Password Encoder

Create:

```java
config/PasswordConfig.java
```

```java
@Configuration
public class PasswordConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
```

---

# Step 9: DTOs

### RegisterRequest

```java
@Data
public class RegisterRequest {

    private String email;

    private String password;

    private Role role;
}
```

---

### LoginRequest

```java
@Data
public class LoginRequest {

    private String email;

    private String password;
}
```

---

# Step 10: Run Application

Open terminal:

```powershell
mvn spring-boot:run
```

You should see:

```text
Started CourseallocationApplication
```

---

# Verify Database

Open DBeaver.

Refresh.

You should see:

```text
users

course
```

tables automatically created.

---

# Step 11: Test Health Check

Create:

```java
@RestController
public class TestController {

    @GetMapping("/test")
    public String test() {
        return "Backend Working";
    }
}
```

Visit:

```text
http://localhost:8080/test
```

Expected:

```text
Backend Working
```

---

## Your Task Now

Complete Steps 1–11.

After that, tell me:

```text
Phase 1 backend setup completed
```

Then we'll build:

### Authentication APIs

* Register
* Login
* JWT generation
* JWT validation
* Security configuration

and you'll have your **first real backend module completed**.
