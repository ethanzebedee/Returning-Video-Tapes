package service.authentication;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.core.io.ClassPathResource;

import com.fasterxml.jackson.databind.ObjectMapper;

import service.core.Account;

/// Main logic for dealing with accounts
public class AuthenticationService {

    private Map<String, Account> accounts = new HashMap<>();

    public AuthenticationService() {

        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream inputStream = new ClassPathResource("accounts.json").getInputStream();
            Account[] accountArray = mapper.readValue(inputStream, Account[].class);

            for (Account account : accountArray) {
                this.accounts.put(account.getUsername(), account);
            }
        } catch (IOException e) {
            System.err.println("Failed to instanciate AuthenticationService");
            e.printStackTrace();
            System.exit(1);
        }
    }

    public boolean exists(Account account) {
        Account storedAccount = accounts.get(account.getUsername());
        if (storedAccount != null && storedAccount.getPassword().equals(account.getPassword())) {
            return true;
        }
        return false;
    }

    // Get an Account with a specific username
    public Account findByUsername(String username) {
        return this.accounts.get(username);
    }

    // Get list of all accounts
    public List<Account> allAccounts() {
        return new ArrayList<>(this.accounts.values());
    }

    // Add an account to the database
    public void addAccount(Account account) {
        this.accounts.put(account.getUsername(), account);
    }
}
