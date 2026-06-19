import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import service.authentication.AuthenticationService;
import service.core.Account;

public class AuthenticationServiceTest {

    @Test
    public void testExists() {
        // Create an instance of the AuthenticationService
        AuthenticationService Service = new AuthenticationService();

        // Create a valid account
        Account validAccount = new Account("admin", "admin");

        // Create an invalid account
        Account invalidAccount = new Account("user", "pass");

        // Test the exists() method with a valid account
        boolean validExists = Service.exists(validAccount);
        Assertions.assertTrue(validExists, "Valid account should exist");

        // Test the exists() method with an invalid account
        boolean invalidExists = Service.exists(invalidAccount);
        Assertions.assertFalse(invalidExists, "Invalid account should not exist");
    }
}
