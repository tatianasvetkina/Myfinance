package org.example.service;

import org.example.model.User;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {

    private UserService service;

    @BeforeEach
    void setUp() {
        service = new UserService();
    }

    @Test
    void registerAndLogin_ShouldWorkCorrectly() {
        assertTrue(service.register("alice", "123"));
        User u = service.login("alice", "123");
        assertNotNull(u);
        assertEquals("alice", u.getLogin());
    }

    @Test
    void login_WithWrongPassword_ShouldFail() {
        service.register("bob", "111");
        assertNull(service.login("bob", "wrong"));
    }

    @Test
    void register_DuplicateUser_ShouldFail() {
        service.register("jack", "111");
        assertFalse(service.register("jack", "222"));
    }
}
