package com.ers.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

@DisplayName("User Model Tests")
class UserTest {

    private User user;

    @BeforeEach
    void setUp() {
        user = new User();
    }

    @Test
    @DisplayName("Should create user with constructor and all fields set correctly")
    void testUserConstructor() {
        User testUser = new User("john_doe", "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThat(testUser.getUsername()).isEqualTo("john_doe");
        assertThat(testUser.getPassword()).isEqualTo("password123");
        assertThat(testUser.getFirstName()).isEqualTo("John");
        assertThat(testUser.getLastName()).isEqualTo("Doe");
        assertThat(testUser.getRole()).isEqualTo(UserRole.EMPLOYEE);
        assertThat(testUser.getDepartment()).isEqualTo("Engineering");
    }

    @Test
    @DisplayName("Should create empty user with default constructor")
    void testEmptyUserConstructor() {
        assertThat(user.getUsername()).isNull();
        assertThat(user.getPassword()).isNull();
        assertThat(user.getFirstName()).isNull();
        assertThat(user.getLastName()).isNull();
    }

    @Test
    @DisplayName("Should set and get ID correctly")
    void testSetAndGetID() {
        user.setID(42);
        assertThat(user.getID()).isEqualTo(42);
    }

    @Test
    @DisplayName("Should handle negative ID")
    void testNegativeID() {
        user.setID(-1);
        assertThat(user.getID()).isEqualTo(-1);
    }

    @Test
    @DisplayName("Should set and get username")
    void testSetAndGetUsername() {
        user.setUsername("alice_smith");
        assertThat(user.getUsername()).isEqualTo("alice_smith");
    }

    @Test
    @DisplayName("Should set and get password")
    void testSetAndGetPassword() {
        String hashedPassword = "hashed_pwd:salt1:salt2";
        user.setPassword(hashedPassword);
        assertThat(user.getPassword()).isEqualTo(hashedPassword);
    }

    @Test
    @DisplayName("Should set and get first name")
    void testSetAndGetFirstName() {
        user.setFirstName("Alice");
        assertThat(user.getFirstName()).isEqualTo("Alice");
    }

    @Test
    @DisplayName("Should set and get last name")
    void testSetAndGetLastName() {
        user.setLastName("Smith");
        assertThat(user.getLastName()).isEqualTo("Smith");
    }

    @Test
    @DisplayName("Should set and get role")
    void testSetAndGetRole() {
        user.setRole(UserRole.MANAGER);
        assertThat(user.getRole()).isEqualTo(UserRole.MANAGER);
    }

    @Test
    @DisplayName("Should set and get department")
    void testSetAndGetDepartment() {
        user.setDepartment("Sales");
        assertThat(user.getDepartment()).isEqualTo("Sales");
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "\t", "\n"})
    @DisplayName("Should handle empty and whitespace usernames")
    void testEmptyAndWhitespaceUsername(String username) {
        user.setUsername(username);
        assertThat(user.getUsername()).isEqualTo(username);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "\t", "\n"})
    @DisplayName("Should handle empty and whitespace passwords")
    void testEmptyAndWhitespacePassword(String password) {
        user.setPassword(password);
        assertThat(user.getPassword()).isEqualTo(password);
    }

    @Test
    @DisplayName("Should handle null values for all fields")
    void testNullFields() {
        user.setUsername(null);
        user.setPassword(null);
        user.setFirstName(null);
        user.setLastName(null);
        user.setRole(null);
        user.setDepartment(null);

        assertThat(user.getUsername()).isNull();
        assertThat(user.getPassword()).isNull();
        assertThat(user.getFirstName()).isNull();
        assertThat(user.getLastName()).isNull();
        assertThat(user.getRole()).isNull();
        assertThat(user.getDepartment()).isNull();
    }

    @Test
    @DisplayName("Should handle special characters in username")
    void testSpecialCharactersInUsername() {
        String specialUsername = "user@#$%^&*()_+-=[]{}|;:',.<>?";
        user.setUsername(specialUsername);
        assertThat(user.getUsername()).isEqualTo(specialUsername);
    }

    @Test
    @DisplayName("Should handle very long username")
    void testVeryLongUsername() {
        String longUsername = "a".repeat(1000);
        user.setUsername(longUsername);
        assertThat(user.getUsername()).isEqualTo(longUsername);
    }

    @Test
    @DisplayName("Should handle both user roles - EMPLOYEE and MANAGER")
    void testBothUserRoles() {
        user.setRole(UserRole.EMPLOYEE);
        assertThat(user.getRole()).isEqualTo(UserRole.EMPLOYEE);
        
        user.setRole(UserRole.MANAGER);
        assertThat(user.getRole()).isEqualTo(UserRole.MANAGER);
    }

    @Test
    @DisplayName("Should allow multiple updates to same user")
    void testMultipleUpdates() {
        user.setUsername("original_user");
        assertThat(user.getUsername()).isEqualTo("original_user");
        
        user.setUsername("updated_user");
        assertThat(user.getUsername()).isEqualTo("updated_user");
        
        user.setUsername("final_user");
        assertThat(user.getUsername()).isEqualTo("final_user");
    }

    @Test
    @DisplayName("Should handle zero ID")
    void testZeroID() {
        user.setID(0);
        assertThat(user.getID()).isZero();
    }

    @Test
    @DisplayName("Should handle very large ID")
    void testVeryLargeID() {
        user.setID(Integer.MAX_VALUE);
        assertThat(user.getID()).isEqualTo(Integer.MAX_VALUE);
    }
}
