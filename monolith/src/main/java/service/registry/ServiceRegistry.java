package service.registry;

import java.util.HashMap;
import java.util.Map;

import service.authentication.AuthenticationService;
import service.inventory.InventoryService;

/**
 * This is an improved service registry implementation that provides better
 * management and retrieval of services.
 *
 * Note: This implementation does not handle concurrency. If your application
 * requires concurrent access to the registry, additional synchronization
 * mechanisms should be implemented.
 * 
 * author Abhijeet, Ethan, Blake
 */
public class ServiceRegistry {
	private static Map<String, Service> services = new HashMap<>();

	public static void bind(String name, Service service) {
		services.put(name, service);
	}

	public static void unbind(String name) {
		services.remove(name);
	}

	public static <T extends Service> T lookup(String name, Class<T> serviceClass) {
		Service service = services.get(name);
		if (service != null && serviceClass.isInstance(service)) {
			return serviceClass.cast(service);
		}
		return null;
	}

	public static String[] list() {
		return services.keySet().toArray(new String[services.size()]);
	}

	// public static AuthenticationService getAuthenticationService() {
	// return lookup("authentication", AuthenticationService.class);
	// }

	// public static InventoryService getInventoryService() {
	// return lookup("inventory", InventoryService.class);
	// }

	// public static PaymentService getPaymentService() {
	// return lookup("payment", PaymentService.class);
	// }
}