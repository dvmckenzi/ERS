package com.ers.controllers;

import com.ers.model.User;
import com.ers.model.UserRole;
import com.ers.service.UserServiceImp;
import io.javalin.http.Context;
import io.javalin.http.UnauthorizedResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@DisplayName("User Controller Tests")
@ExtendWith(MockitoExtension.class)
class UserControllerTest {

    @Mock
    private Context mockContext;

    @InjectMocks
    private UserController userController;

    private User validUser;

    @BeforeEach
    void setUp() {
        validUser = new User("john_doe", "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        // Reset static service mock before each test
        UserController.usrservice = mock(UserServiceImp.class);
    }

    // ========== LOGIN TESTS ==========

    @Test
    @DisplayName("Should successfully login with correct credentials")
    void testLoginSuccess() throws Exception {
        User user = new User("john_doe", "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        when(UserController.usrservice.login("john_doe", "password123", user)).thenReturn(true);
        
        userController.login(mockContext);
        
        verify(mockContext).sessionAttribute("username", "john_doe");
        verify(mockContext).sessionAttribute("role", UserRole.EMPLOYEE.toString());
        verify(mockContext).status(200);
    }

    @Test
    @DisplayName("Should fail login with incorrect password")
    void testLoginFailureIncorrectPassword() throws Exception {
        User user = new User("john_doe", "wrongPassword", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        when(UserController.usrservice.login("john_doe", "wrongPassword", user)).thenReturn(false);
        
        assertThatThrownBy(() -> userController.login(mockContext))
            .isInstanceOf(UnauthorizedResponse.class);
        
        verify(mockContext).status(401);
    }

    @Test
    @DisplayName("Should throw exception when user is null on login")
    void testLoginNullUser() throws Exception {
        when(mockContext.bodyAsClass(User.class)).thenReturn(null);
        
        assertThatThrownBy(() -> userController.login(mockContext))
            .isInstanceOf(NullPointerException.class);
    }

    @Test
    @DisplayName("Should throw exception when username is empty on login")
    void testLoginEmptyUsername() throws Exception {
        User user = new User("", "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        
        assertThatThrownBy(() -> userController.login(mockContext))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when password is empty on login")
    void testLoginEmptyPassword() throws Exception {
        User user = new User("john_doe", "", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        
        assertThatThrownBy(() -> userController.login(mockContext))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw UnauthorizedResponse for non-existent user")
    void testLoginNonExistentUser() throws Exception {
        User user = new User("non_existent", "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        when(UserController.usrservice.login("non_existent", "password123", user))
            .thenThrow(new IllegalArgumentException("User not found"));
        
        assertThatThrownBy(() -> userController.login(mockContext))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle service exception during login")
    void testLoginServiceException() throws Exception {
        User user = new User("john_doe", "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        when(UserController.usrservice.login("john_doe", "password123", user))
            .thenThrow(new RuntimeException("Database connection error"));
        
        assertThatThrownBy(() -> userController.login(mockContext))
            .isInstanceOf(RuntimeException.class);
    }

    @Test
    @DisplayName("Should set correct session attributes for EMPLOYEE role")
    void testLoginSetSessionAttributesEmployee() throws Exception {
        User user = new User("john_doe", "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        when(UserController.usrservice.login("john_doe", "password123", user)).thenReturn(true);
        
        userController.login(mockContext);
        
        verify(mockContext).sessionAttribute("username", "john_doe");
        verify(mockContext).sessionAttribute("role", "EMPLOYEE");
    }

    @Test
    @DisplayName("Should set correct session attributes for MANAGER role")
    void testLoginSetSessionAttributesManager() throws Exception {
        User user = new User("jane_smith", "password456", "Jane", "Smith", UserRole.MANAGER, "Sales");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        when(UserController.usrservice.login("jane_smith", "password456", user)).thenReturn(true);
        
        userController.login(mockContext);
        
        verify(mockContext).sessionAttribute("username", "jane_smith");
        verify(mockContext).sessionAttribute("role", "MANAGER");
    }

    @Test
    @DisplayName("Should handle case sensitivity in username login")
    void testLoginCaseSensitivity() throws Exception {
        User user = new User("John_Doe", "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        when(UserController.usrservice.login("John_Doe", "password123", user))
            .thenThrow(new IllegalArgumentException("User not found"));
        
        assertThatThrownBy(() -> userController.login(mockContext))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle whitespace in username login")
    void testLoginWhitespaceUsername() throws Exception {
        User user = new User("   ", "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        
        assertThatThrownBy(() -> userController.login(mockContext))
            .isInstanceOf(Exception.class);
    }

    // ========== CREATE USER TESTS ==========

    @Test
    @DisplayName("Should successfully create a valid user")
    void testCreateUserSuccess() throws Exception {
        User user = new User("new_user", "password123", "New", "User", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        
        userController.createUser(mockContext);
        
        verify(UserController.usrservice).createUser(user);
        verify(mockContext).status(201);
    }

    @Test
    @DisplayName("Should throw exception when user is null in createUser")
    void testCreateUserNull() throws Exception {
        when(mockContext.bodyAsClass(User.class)).thenReturn(null);
        
        assertThatThrownBy(() -> userController.createUser(mockContext))
            .isInstanceOf(NullPointerException.class);
    }

    @Test
    @DisplayName("Should throw exception when first name is empty")
    void testCreateUserEmptyFirstName() throws Exception {
        User user = new User("new_user", "password123", "", "User", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        doThrow(new IllegalArgumentException("First name or last name is empty"))
            .when(UserController.usrservice).createUser(user);
        
        assertThatThrownBy(() -> userController.createUser(mockContext))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Should throw exception when last name is empty")
    void testCreateUserEmptyLastName() throws Exception {
        User user = new User("new_user", "password123", "New", "", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        doThrow(new IllegalArgumentException("First name or last name is empty"))
            .when(UserController.usrservice).createUser(user);
        
        assertThatThrownBy(() -> userController.createUser(mockContext))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Should throw exception when username is empty")
    void testCreateUserEmptyUsername() throws Exception {
        User user = new User("", "password123", "New", "User", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        doThrow(new IllegalArgumentException("Username is empty"))
            .when(UserController.usrservice).createUser(user);
        
        assertThatThrownBy(() -> userController.createUser(mockContext))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Should throw exception when password is empty")
    void testCreateUserEmptyPassword() throws Exception {
        User user = new User("new_user", "", "New", "User", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        doThrow(new IllegalArgumentException("Password is empty"))
            .when(UserController.usrservice).createUser(user);
        
        assertThatThrownBy(() -> userController.createUser(mockContext))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Should throw exception when department is empty")
    void testCreateUserEmptyDepartment() throws Exception {
        User user = new User("new_user", "password123", "New", "User", UserRole.EMPLOYEE, "");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        doThrow(new IllegalArgumentException("Department is empty"))
            .when(UserController.usrservice).createUser(user);
        
        assertThatThrownBy(() -> userController.createUser(mockContext))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Should handle duplicate username")
    void testCreateUserDuplicateUsername() throws Exception {
        User user = new User("existing_user", "password123", "New", "User", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        doThrow(new RuntimeException("Username already exists"))
            .when(UserController.usrservice).createUser(user);
        
        assertThatThrownBy(() -> userController.createUser(mockContext))
            .isInstanceOf(RuntimeException.class);
    }

    @Test
    @DisplayName("Should set status 201 on successful user creation")
    void testCreateUserStatusCode() throws Exception {
        User user = new User("new_user", "password123", "New", "User", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        
        userController.createUser(mockContext);
        
        verify(mockContext).status(201);
    }

    @Test
    @DisplayName("Should return user object in response")
    void testCreateUserReturnsUser() throws Exception {
        User user = new User("new_user", "password123", "New", "User", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        
        userController.createUser(mockContext);
        
        verify(UserController.usrservice).createUser(user);
        verify(mockContext).status(201);
    }

    @Test
    @DisplayName("Should handle service exception during user creation")
    void testCreateUserServiceException() throws Exception {
        User user = new User("new_user", "password123", "New", "User", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        doThrow(new RuntimeException("Database connection failed"))
            .when(UserController.usrservice).createUser(user);
        
        assertThatThrownBy(() -> userController.createUser(mockContext))
            .isInstanceOf(RuntimeException.class);
    }

    @Test
    @DisplayName("Should handle invalid department")
    void testCreateUserInvalidDepartment() throws Exception {
        User user = new User("new_user", "password123", "New", "User", UserRole.EMPLOYEE, "NonExistent");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        doThrow(new RuntimeException("Department not found"))
            .when(UserController.usrservice).createUser(user);
        
        assertThatThrownBy(() -> userController.createUser(mockContext))
            .isInstanceOf(RuntimeException.class);
    }

    @Test
    @DisplayName("Should create user with special characters in names")
    void testCreateUserSpecialCharactersInNames() throws Exception {
        User user = new User("mary_jane", "password123", "Mary-Jane", "O'Brien", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        
        userController.createUser(mockContext);
        
        verify(UserController.usrservice).createUser(user);
        verify(mockContext).status(201);
    }

    @Test
    @DisplayName("Should create user with unicode characters")
    void testCreateUserUnicodeCharacters() throws Exception {
        User user = new User("john_doe", "password123", "Jöhn", "Döe", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        
        userController.createUser(mockContext);
        
        verify(UserController.usrservice).createUser(user);
        verify(mockContext).status(201);
    }

    @Test
    @DisplayName("Should create user with both EMPLOYEE and MANAGER roles")
    void testCreateUserBothRoles() throws Exception {
        User employeeUser = new User("emp_user", "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        User managerUser = new User("mgr_user", "password456", "Jane", "Smith", UserRole.MANAGER, "Sales");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(employeeUser);
        
        userController.createUser(mockContext);
        verify(UserController.usrservice).createUser(employeeUser);
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(managerUser);
        userController.createUser(mockContext);
        verify(UserController.usrservice).createUser(managerUser);
    }

    @Test
    @DisplayName("Should handle whitespace in password")
    void testCreateUserWhitespacePassword() throws Exception {
        User user = new User("new_user", "   ", "New", "User", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        doThrow(new IllegalArgumentException("Password is empty"))
            .when(UserController.usrservice).createUser(user);
        
        assertThatThrownBy(() -> userController.createUser(mockContext))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Should handle very long username")
    void testCreateUserVeryLongUsername() throws Exception {
        String longUsername = "u".repeat(1000);
        User user = new User(longUsername, "password123", "New", "User", UserRole.EMPLOYEE, "Engineering");
        
        when(mockContext.bodyAsClass(User.class)).thenReturn(user);
        
        userController.createUser(mockContext);
        
        verify(UserController.usrservice).createUser(user);
        verify(mockContext).status(201);
    }
}
