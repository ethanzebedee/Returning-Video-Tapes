package service.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import service.core.Account;
import service.core.Payment;
import service.core.VideoTape;
import service.payments.PaymentService;

import java.util.List;

@RestController
public class PaymentController {

    private final PaymentService paymentService;

    @Autowired
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/accounts/{accountId}/payments")
    public ResponseEntity<List<Payment>> getPayments(@PathVariable("accountId") String accountId) {
        // Assuming you have a mechanism to retrieve the account based on the accountId
        Account account = getAccountById(accountId);

        if (account == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        List<Payment> payments = paymentService.getPayments(account);
        return ResponseEntity.status(HttpStatus.OK).body(payments);
    }

    @PostMapping("/accounts/{accountId}/payments/{videoTapeId}/{amount}")
    public ResponseEntity<Payment> makePayment(@PathVariable("accountId") String accountId,
            @PathVariable("videoTapeId") String videoTapeId,
            @PathVariable("amount") double amount) {
        // Assuming you have a mechanism to retrieve the account and video tape based on
        // the provided ids
        Account account = getAccountById(accountId);
        VideoTape videoTape = getVideoTapeById(videoTapeId);

        if (account == null || videoTape == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        paymentService.makePayment(account, videoTape, amount);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    // Mock methods to retrieve Account and VideoTape based on their respective ids
    private Account getAccountById(String accountId) {
        // Implement your logic to retrieve Account from the repository or any other
        // data source
        // Return null if the account does not exist
        return null;
    }

    private VideoTape getVideoTapeById(String videoTapeId) {
        // Implement your logic to retrieve VideoTape from the repository or any other
        // data source
        // Return null if the video tape does not exist
        return null;
    }
}
