package service.broker;

import java.util.ArrayList;
import java.util.List;

import service.core.Account;
import service.core.Payment;
import service.core.VideoTape;
import service.registry.ServiceRegistry;
import service.authentication.AuthenticationService;
import service.inventory.InventoryService;
import service.payments.PaymentService;

/**
 * Implementation of the broker service that uses the Service Registry.
 * 
 * @author Abhijeet, Ethan, Blake
 *
 */
public class LocalBrokerService {

    private AuthenticationService authenticationService;
    private InventoryService inventoryService;
    private PaymentService paymentService;

    public LocalBrokerService() {
        // this.authenticationService = ServiceRegistry.getAuthenticationService();
        // this.inventoryService = ServiceRegistry.getInventoryService();
        // this.paymentService = ServiceRegistry.getPaymentService();
    }

    public boolean getAccount(Account account) {
        return authenticationService.exists(account);
    }

    public List<VideoTape> getInventory(Account account) {
        return inventoryService.getInventory(account);
    }

    public List<Payment> getPayments(Account account) {
        return paymentService.getPayments(account);
    }
}
