package service.payments;

import java.util.ArrayList;
import java.util.List;

import service.core.Account;
import service.core.Payment;

public class PaymentRepository {

    private List<Payment> paymentData; // In-memory storage for simplicity

    public PaymentRepository() {
        this.paymentData = new ArrayList<>();
    }

    public List<Payment> getPaymentsForAccount(Account account) {
        List<Payment> payments = new ArrayList<>();
        for (Payment payment : paymentData) {
            if (payment.getUsername().equals(account.getUsername())) {
                payments.add(payment);
            }
        }
        return payments;
    }

    public void addPayment(Payment payment) {
        paymentData.add(payment);
    }
}
