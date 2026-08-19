package com.ers.service;

import com.ers.dao.UserDAOImp;
import com.ers.model.User;
import com.ers.model.UserRole;
import com.ers.utils.UserCreateException;
import com.ers.utils.UserLoginException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class UserServiceImpTest {
    private UserDAOImp originalDao;

    @BeforeEach
    void setUp() {
        originalDao = UserServiceImp.userDAO;
    }

    @AfterEach
    void tearDown() {
        UserServiceImp.userDAO = originalDao;
    }

    private User validUser() {
        return new User("alice", "StrongPass!1", "Alice", "Smith", UserRole.EMPLOYEE, "Engineering");
    }

    static Stream<User> invalidUserInputs() {
        return Stream.of(
                new User("", "StrongPass!1", "Alice", "Smith", UserRole.EMPLOYEE, "Engineering"),
                new User("alice", "StrongPass!1", "", "Smith", UserRole.EMPLOYEE, "Engineering"),
                new User("alice", "StrongPass!1", "Alice", "", UserRole.EMPLOYEE, "Engineering"),
                new User("alice", "", "Alice", "Smith", UserRole.EMPLOYEE, "Engineering"),
                new User("alice", "StrongPass!1", "Alice", "Smith", UserRole.EMPLOYEE, "")
        );
    }

    @Test
    void createUser_WhenUserIsNull_ThrowsUserCreateException() throws Exception {
        UserServiceImp service = new UserServiceImp();
        UserDAOImp mockDao = mock(UserDAOImp.class);
        UserServiceImp.userDAO = mockDao;

        assertThrows(UserCreateException.class, () -> service.createUser(null));
        verifyNoInteractions(mockDao);
    }

    @ParameterizedTest
    @MethodSource("invalidUserInputs")
    void createUser_WhenRequiredFieldIsBlank_ThrowsUserCreateException(User user) throws Exception {
        UserServiceImp service = new UserServiceImp();
        UserDAOImp mockDao = mock(UserDAOImp.class);
        UserServiceImp.userDAO = mockDao;

        assertThrows(UserCreateException.class, () -> service.createUser(user));
        verifyNoInteractions(mockDao);
    }

    @Test
    void createUser_WhenUserIsValid_CallsDaoCreateUser() throws Exception {
        UserServiceImp service = new UserServiceImp();
        UserDAOImp mockDao = mock(UserDAOImp.class);
        UserServiceImp.userDAO = mockDao;
        User user = validUser();

        assertDoesNotThrow(() -> service.createUser(user));
        verify(mockDao).createUser(user);
    }

    @Test
    void login_WhenUsernameIsMissing_ThrowsUserLoginException() throws Exception {
        UserServiceImp service = new UserServiceImp();
        UserDAOImp mockDao = mock(UserDAOImp.class);
        UserServiceImp.userDAO = mockDao;
        User user = validUser();

        when(mockDao.getHashedPwd("missing-user", user)).thenReturn(null);

        assertThrows(UserLoginException.class, () -> service.login("missing-user", "StrongPass!1", user));
    }

    @Test
    void login_WhenPasswordDoesNotMatch_ThrowsUserLoginException() throws Exception {
        UserServiceImp service = new UserServiceImp();
        UserDAOImp mockDao = mock(UserDAOImp.class);
        UserServiceImp.userDAO = mockDao;
        User user = validUser();

        when(mockDao.getHashedPwd("alice", user)).thenReturn("different-password");

        assertThrows(UserLoginException.class, () -> service.login("alice", "StrongPass!1", user));
    }

    @Test
    void login_WhenCredentialsMatch_DoesNotThrow() throws Exception {
        UserServiceImp service = new UserServiceImp();
        UserDAOImp mockDao = mock(UserDAOImp.class);
        UserServiceImp.userDAO = mockDao;
        User user = validUser();

        when(mockDao.getHashedPwd("alice", user)).thenReturn("StrongPass!1");

        assertDoesNotThrow(() -> service.login("alice", "StrongPass!1", user));
        verify(mockDao).getHashedPwd("alice", user);
    }
}
