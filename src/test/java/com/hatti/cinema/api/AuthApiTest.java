package com.hatti.cinema.api;

import com.hatti.cinema.dto.auth.LoginRequest;
import com.hatti.cinema.dto.auth.RegisterRequest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;


import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

class AuthApiTest extends BaseApiTest {

    @Test
    void loginWithValidCredentialsReturnsToken() {
        given()
                .contentType(ContentType.JSON)
                .body(new LoginRequest("admin@cinema.local", "admin12345"))
                .when()
                .post("/api/auth/login")
                .then()
                .statusCode(200)
                .body("token", notNullValue());
    }

    @Test
    void loginWithWrongPasswordIsRejected() {
        given()
                .contentType(ContentType.JSON)
                .body(new LoginRequest("admin@cinema.local", "wrong-password"))
                .when()
                .post("/api/auth/login")
                .then()
                .statusCode(401)
                .body("message", equalTo("Invalid email or password."));
    }

    @Test
    void loginWithUnknownEmailReturnsSameError() {
        given()
                .contentType(ContentType.JSON)
                .body(new LoginRequest("nobody@cinema.local", "wrong-password"))
                .when()
                .post("/api/auth/login")
                .then()
                .statusCode(401)
                .body("message", equalTo("Invalid email or password."));
    }

    @Test
    void registeringTakenEmailIsRejected() {
        given()
                .contentType(ContentType.JSON)
                .body(new RegisterRequest("admin@cinema.local", "password123", "Test", "User"))
                .when()
                .post("/api/auth/register")
                .then()
                .statusCode(409)
                .body("message", equalTo("Email is already registered."));
    }

    @Test
    void registrationIgnoresRequestedRole() {
        given()
                .contentType(ContentType.JSON)
                .body(Map.of(
                        "email", "sneaky@cinema.local",
                        "password", "password123",
                        "firstName", "Sneaky",
                        "lastName", "User",
                        "role", "ADMIN"))
                .when()
                .post("/api/auth/register")
                .then()
                .statusCode(201)
                .body("role", equalTo("USER"));
    }
}