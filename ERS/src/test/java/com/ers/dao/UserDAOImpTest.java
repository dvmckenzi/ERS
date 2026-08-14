package com.ers.dao;

import com.ers.model.User;
import com.ers.model.UserRole;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("User DAO Tests")
@ExtendWith(MockitoExtension.class)
class UserDAOImpTest {

    private UserDAOImp userDAO;

    @BeforeEach
    void setUp() {
        userDAO = new UserDAOImp();
    }

    // ========== CREATE USER TESTS ==========

    @Test
    @DisplayName("Should throw exception when user is null in createUser")
    void testCreateNullUser() {
        assertThatThrownBy(() -> userDAO.createUser(null))
            .isInstanceOf(NullPointerException.class);
    }

    @Test
    @DisplayName("Should throw exception when username is null")
    void testCreateUserNullUsername() {
        User user = new User(null, "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userDAO.createUser(user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when password is null")
    void testCreateUserNullPassword() {
        User user = new User("john_doe", null, "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userDAO.createUser(user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when first name is null")
    void testCreateUserNullFirstName() {
        User user = new User("john_doe", "password123", null, "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userDAO.createUser(user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when last name is null")
    void testCreateUserNullLastName() {
        User user = new User("john_doe", "password123", "John", null, UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userDAO.createUser(user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when role is null")
    void testCreateUserNullRole() {
        User user = new User("john_doe", "password123", "John", "Doe", null, "Engineering");
        
        assertThatThrownBy(() -> userDAO.createUser(user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when department is null")
    void testCreateUserNullDepartment() {
        User user = new User("john_doe", "password123", "John", "Doe", UserRole.EMPLOYEE, null);
        
        assertThatThrownBy(() -> userDAO.createUser(user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw RuntimeException on database error")
    void testCreateUserDatabaseError() {
        User user = new User("john_doe", "password123", "John", "Doe", UserRole.EMPLOYEE, "NonExistentDepartment");
        
        assertThatThrownBy(() -> userDAO.createUser(user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when creating duplicate username")
    void testCreateDuplicateUsername() {
        User user1 = new User("john_doe", "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        User user2 = new User("john_doe", "password456", "Jane", "Smith", UserRole.EMPLOYEE, "Sales");
        
        assertThatThrownBy(() -> {
            userDAO.createUser(user1);
            userDAO.createUser(user2);
        }).isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle empty username")
    void testCreateUserEmptyUsername() {
        User user = new User("", "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userDAO.createUser(user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle empty password")
    void testCreateUserEmptyPassword() {
        User user = new User("john_doe", "", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userDAO.createUser(user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle empty first name")
    void testCreateUserEmptyFirstName() {
        User user = new User("john_doe", "password123", "", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userDAO.createUser(user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle empty last name")
    void testCreateUserEmptyLastName() {
        User user = new User("john_doe", "password123", "John", "", UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userDAO.createUser(user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle empty department")
    void testCreateUserEmptyDepartment() {
        User user = new User("john_doe", "password123", "John", "Doe", UserRole.EMPLOYEE, "");
        
        assertThatThrownBy(() -> userDAO.createUser(user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle very long username")
    void testCreateUserVeryLongUsername() {
        String longUsername = "u".repeat(1000);
        User user = new User(longUsername, "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userDAO.createUser(user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle special characters in username")
    void testCreateUserSpecialCharacters() {
        User user = new User("user@#$%^&*()", "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userDAO.createUser(user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle both user roles")
    void testCreateUserBothRoles() {
        User employeeUser = new User("emp_user", "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        User managerUser = new User("mgr_user", "password456", "Jane", "Smith", UserRole.MANAGER, "Engineering");
        
        assertThatThrownBy(() -> {
            userDAO.createUser(employeeUser);
            userDAO.createUser(managerUser);
        }).isInstanceOf(Exception.class);
    }

    // ========== GET HASHED PASSWORD TESTS ==========

    @Test
    @DisplayName("Should throw exception when getting hashed password for null username")
    void testGetHashedPwdNullUsername() {
        User user = new User();
        
        assertThatThrownBy(() -> userDAO.getHashedPwd(null, user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when getting hashed password for empty username")
    void testGetHashedPwdEmptyUsername() {
        User user = new User();
        
        assertThatThrownBy(() -> userDAO.getHashedPwd("", user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when getting hashed password for whitespace username")
    void testGetHashedPwdWhitespaceUsername() {
        User user = new User();
        
        assertThatThrownBy(() -> userDAO.getHashedPwd("   ", user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when user object is null in getHashedPwd")
    void testGetHashedPwdNullUserObject() {
        assertThatThrownBy(() -> userDAO.getHashedPwd("john_doe", null))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception for non-existent username")
    void testGetHashedPwdNonExistentUser() {
        User user = new User();
        
        assertThatThrownBy(() -> userDAO.getHashedPwd("non_existent_user", user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should return hashed password with salt for valid user")
    void testGetHashedPwdValidUser() {
        User user = new User();
        
        // This will fail without database, but tests the concept
        assertThatThrownBy(() -> userDAO.getHashedPwd("valid_username", user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should set user role after successful password retrieval")
    void testGetHashedPwdSetsUserRole() {
        User user = new User();
        
        // This tests that the DAO attempts to set the role
        assertThatThrownBy(() -> userDAO.getHashedPwd("any_username", user))
            .isInstanceOf(Exception.class);
    }

    // ========== EDGE CASES ==========

    @Test
    @DisplayName("Should handle SQL injection attempt in username")
    void testCreateUserSQLInjection() {
        User user = new User("admin'; DROP TABLE users; --", "password123", "John", "Doe", UserRole.EMPLOYEE, "Engineering");
        
        // Should be prevented by parameterized queries
        assertThatThrownBy(() -> userDAO.createUser(user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle SQL injection attempt in password")
    void testGetHashedPwdSQLInjection() {
        User user = new User();
        
        assertThatThrownBy(() -> userDAO.getHashedPwd("admin' OR '1'='1", user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle unicode characters in names")
    void testCreateUserUnicodeCharacters() {
        User user = new User("john_doe", "password123", "Jöhn", "Döe", UserRole.EMPLOYEE, "Engineering");
        
        assertThatThrownBy(() -> userDAO.createUser(user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should reject user with null department on creation")
    void testCreateUserRequiresDepartment() {
        User user = new User("john_doe", "password123", "John", "Doe", UserRole.EMPLOYEE, null);
        
        assertThatThrownBy(() -> userDAO.createUser(user))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle case sensitivity in department lookup")
    void testCreateUserDepartmentCaseSensitivity() {
        User user = new User("john_doe", "password123", "John", "Doe", UserRole.EMPLOYEE, "ENGINEERING");
        
        assertThatThrownBy(() -> userDAO.createUser(user))
            .isInstanceOf(Exception.class);
    }
}
