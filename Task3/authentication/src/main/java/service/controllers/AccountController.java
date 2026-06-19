package service.controllers;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import service.authentication.AuthenticationService;
import service.core.Account;

@RestController
public class AccountController {
    private AuthenticationService service = new AuthenticationService();

    @Value("${server.port}")
    private int port;

    private String getHost() {
        try {
            return InetAddress.getLocalHost().getHostAddress() + ":" + port;
        } catch (UnknownHostException e) {
            return "localhost:" + port;
        }
    }

    /*
     * GET /accounts/
     * 
     * Return a list of all accounts
     */
    @GetMapping(value = "/accounts", produces = "application/json")
    public ResponseEntity<ArrayList<String>> getAccounts() {
        ArrayList<String> list = new ArrayList<>();
        for (Account account : service.allAccounts()) {
            list.add("http:" + getHost() + "/accounts/" + account.getUsername());
        }

        return ResponseEntity.status(HttpStatus.OK).body(list);
    }

    /*
     * GET /accounts/{username}
     * 
     * Get the Account with a specific username
     */
    @GetMapping(value = "/accounts/{username}", produces = { "application/json" })
    public ResponseEntity<Account> getAccount(@PathVariable String username) {
        Account account = service.findByUsername(username);

        if (account == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.status(HttpStatus.OK).body(account);
    }

    /*
     * POST /accounts
     * 
     * Create a new account
     * 
     * Body:
     * Json {
     * "username": <USERNAME>,
     * "password": "<PASSWORD>"
     * }
     */
    @PostMapping(value = "/accounts", consumes = "application/json")
    public ResponseEntity<Account> createAccount(@RequestBody CreateAccountRequest request) {
        Account account = new Account(request.getUsername(), request.getPassword());
        service.addAccount(account);

        String url = "http://" + getHost() + "/accounts/" + account.getUsername();

        return ResponseEntity.status(HttpStatus.CREATED).header("Location", url).header("Content-Location", url)
                .body(account);
    }

    public static class CreateAccountRequest {
        private String username;
        private String password;

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }
}
