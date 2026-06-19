package service.payments;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.util.Random;

import service.core.Account;
import service.core.Payment;
import service.core.VideoTape;

public class PaymentService {

    private PaymentRepository paymentRepository; // Assuming a repository for accessing payment data

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public List<Payment> getPayments(Account account) {
        List<Payment> payments = paymentRepository.getPaymentsForAccount(account);
        return new ArrayList<>(payments);
    }

    public void makePayment(Account account, VideoTape videoTape, double amount) {

        String referenceCode = String.valueOf(new Random().nextInt(100));

        Payment payment = new Payment(account.getUsername(), videoTape.getTitle() + referenceCode, videoTape.getTitle(),
                LocalDate.now(), amount);

        paymentRepository.addPayment(payment);
    }
}
