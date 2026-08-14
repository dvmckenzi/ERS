package com.ers.service;

import com.ers.model.User;
import com.ers.model.UserRole;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

@DisplayName("User Service Tests")
class UserServiceImpTest {

    private UserServiceImp userService;
    private User validUser;

    @BeforeEach
    void setUp() {
        userService = new UserServiceImp();
        validUser = new User("john_doe", "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
    }

    // ========== CREATE USER TESTS ==========

    @Test
    @DisplayName("Should successfully create a valid user")
    void testCreateValidUser() {
        User user = new User("alice_smith", "securePass123", "Alice", "Smith", UserRole.EMPLOYEE, "Sales");
        
        assertThatNoException().isThrownBy(() -> userService.createUser(user));
    }

    @Test
    @DisplayName("Should throw exception when user is null")
    void testCreateNullUser() {
        assertThatThrownBy(() -> userService.createUser(null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("User is empty");
    }

    @Test
    @DisplayName("Should throw exception when first name is empty")
    void testCreateUserEmptyFirstName() {
        User user = new User("john_doe", "password123", "", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userService.createUser(user))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("First name or last name is empty");
    }

    @Test
    @DisplayName("Should throw exception when last name is empty")
    void testCreateUserEmptyLastName() {
        User user = new User("john_doe", "password123", "John", "", UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userService.createUser(user))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("First name or last name is empty");
    }

    @Test
    @DisplayName("Should throw exception when first name is whitespace")
    void testCreateUserWhitespaceFirstName() {
        User user = new User("john_doe", "password123", "   ", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userService.createUser(user))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("First name or last name is empty");
    }

    @Test
    @DisplayName("Should throw exception when last name is whitespace")
    void testCreateUserWhitespaceLastName() {
        User user = new User("john_doe", "password123", "John", "\t\n", UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userService.createUser(user))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("First name or last name is empty");
    }

    @Test
    @DisplayName("Should throw exception when username is empty")
    void testCreateUserEmptyUsername() {
        User user = new User("", "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userService.createUser(user))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Username is empty");
    }

    @Test
    @DisplayName("Should throw exception when username is whitespace")
    void testCreateUserWhitespaceUsername() {
        User user = new User("   ", "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userService.createUser(user))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Username is empty");
    }

    @Test
    @DisplayName("Should throw exception when password is empty")
    void testCreateUserEmptyPassword() {
        User user = new User("john_doe", "", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userService.createUser(user))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Password is empty");
    }

    @Test
    @DisplayName("Should throw exception when password is only whitespace")
    void testCreateUserWhitespacePassword() {
        User user = new User("john_doe", "   ", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userService.createUser(user))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Password is empty");
    }

    @Test
    @DisplayName("Should throw exception when department is empty")
    void testCreateUserEmptyDepartment() {
        User user = new User("john_doe", "password123", "John", "Doe", UserRole.EMPLOYEE, "");
        
        assertThatThrownBy(() -> userService.createUser(user))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Department is empty");
    }

    @Test
    @DisplayName("Should throw exception when department is whitespace")
    void testCreateUserWhitespaceDepartment() {
        User user = new User("john_doe", "password123", "John", "Doe", UserRole.EMPLOYEE, "\t\n");
        
        assertThatThrownBy(() -> userService.createUser(user))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Department is empty");
    }

    @Test
    @DisplayName("Should handle password with special characters")
    void testCreateUserSpecialCharPassword() {
        User user = new User("john_doe", "P@$$w0rd!#%&*", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatNoException().isThrownBy(() -> userService.createUser(user));
    }

    @Test
    @DisplayName("Should handle very long password")
    void testCreateUserVeryLongPassword() {
        String longPassword = "a".repeat(1000);
        User user = new User("john_doe", longPassword, "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatNoException().isThrownBy(() -> userService.createUser(user));
    }

    @Test
    @DisplayName("Should handle very long username")
    void testCreateUserVeryLongUsername() {
        String longUsername = "user_" + "a".repeat(500);
        User user = new User(longUsername, "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatNoException().isThrownBy(() -> userService.createUser(user));
    }

    @Test
    @DisplayName("Should handle employee role")
    void testCreateUserEmployeeRole() {
        User user = new User("john_doe", "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatNoException().isThrownBy(() -> userService.createUser(user));
        assertThat(user.getRole()).isEqualTo(UserRole.EMPLOYEE);
    }

    @Test
    @DisplayName("Should handle manager role")
    void testCreateUserManagerRole() {
        User user = new User("alice_smith", "password123", "Alice", "Smith", UserRole.MANAGER, "Sales");
        
        assertThatNoException().isThrownBy(() -> userService.createUser(user));
        assertThat(user.getRole()).isEqualTo(UserRole.MANAGER);
    }

    @Test
    @DisplayName("Should hash password and add salt")
    void testPasswordIsHashedAndSalted() throws Exception {
        User user = new User("john_doe", "originalPassword", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        String originalPassword = user.getPassword();
        
        userService.createUser(user);
        
        // After creation, password should be hashed and contain salt
        String hashedPassword = user.getPassword();
        assertThat(hashedPassword).isNotEqualTo(originalPassword);
        assertThat(hashedPassword).contains(":");
    }

    // ========== LOGIN TESTS ==========

    @Test
    @DisplayName("Should throw exception when login with non-existent username")
    void testLoginNonExistentUser() {
        User user = new User();
        
        assertThatThrownBy(() -> userService.login("non_existent_user", "anyPassword", user))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("User not found");
    }

    @Test
    @DisplayName("Should throw exception when username is null")
    void testLoginNullUsername() {
        User user = new User();
        
        assertThatThrownBy(() -> userService.login(null, "password123", user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when password is null")
    void testLoginNullPassword() {
        User user = new User();
        
        assertThatThrownBy(() -> userService.login("john_doe", null, user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when user object is null")
    void testLoginNullUserObject() {
        assertThatThrownBy(() -> userService.login("john_doe", "password123", null))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle empty username")
    void testLoginEmptyUsername() {
        User user = new User();
        
        assertThatThrownBy(() -> userService.login("", "password123", user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle empty password")
    void testLoginEmptyPassword() {
        User user = new User();
        
        assertThatThrownBy(() -> userService.login("john_doe", "", user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle whitespace username")
    void testLoginWhitespaceUsername() {
        User user = new User();
        
        assertThatThrownBy(() -> userService.login("   ", "password123", user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle whitespace password")
    void testLoginWhitespacePassword() {
        User user = new User();
        
        assertThatThrownBy(() -> userService.login("john_doe", "   ", user))
            .isInstanceOf(Exception.class);
    }

    // ========== LOGOUT TESTS ==========

    @Test
    @DisplayName("Should execute logout without throwing exception")
    void testLogout() {
        assertThatNoException().isThrownBy(() -> userService.logout());
    }

    // ========== EDGE CASES ==========

    @Test
    @DisplayName("Should reject user with null first name")
    void testCreateUserNullFirstName() {
        User user = new User("john_doe", "password123", null, "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userService.createUser(user))
            .isInstanceOf(NullPointerException.class);
    }

    @Test
    @DisplayName("Should reject user with null last name")
    void testCreateUserNullLastName() {
        User user = new User("john_doe", "password123", "John", null, UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userService.createUser(user))
            .isInstanceOf(NullPointerException.class);
    }

    @Test
    @DisplayName("Should reject user with null username")
    void testCreateUserNullUsername() {
        User user = new User(null, "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userService.createUser(user))
            .isInstanceOf(NullPointerException.class);
    }

    @Test
    @DisplayName("Should reject user with null password")
    void testCreateUserNullPassword() {
        User user = new User("john_doe", null, "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userService.createUser(user))
            .isInstanceOf(NullPointerException.class);
    }

    @Test
    @DisplayName("Should reject user with null department")
    void testCreateUserNullDepartment() {
        User user = new User("john_doe", "password123", "John", "Doe", UserRole.EMPLOYEE, null);
        
        assertThatThrownBy(() -> userService.createUser(user))
            .isInstanceOf(NullPointerException.class);
    }

    @Test
    @DisplayName("Should handle unicode characters in names")
    void testCreateUserUnicodeNames() {
        User user = new User("john_doe", "password123", "Jöhn", "Döe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatNoException().isThrownBy(() -> userService.createUser(user));
    }

    @Test
    @DisplayName("Should handle names with hyphens and apostrophes")
    void testCreateUserHyphenatedNames() {
        User user = new User("mary_jane", "password123", "Mary-Jane", "O'Brien", UserRole.EMPLOYEE, "Engineering");
        
        assertThatNoException().isThrownBy(() -> userService.createUser(user));
    }

    @ParameterizedTest
    @ValueSource(strings = {"Engineering", "Sales", "HR", "Finance", "Operations"})
    @DisplayName("Should create users in different departments")
    void testCreateUsersInDifferentDepartments(String department) {
        User user = new User("john_" + department, "password123", "John", "Doe", UserRole.EMPLOYEE, department);
        
        assertThatNoException().isThrownBy(() -> userService.createUser(user));
    }
}
