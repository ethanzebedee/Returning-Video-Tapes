package service.inventory;

import java.util.ArrayList;
import java.util.List;

import service.core.Account;
import service.core.VideoTape;

public class InventoryService {

    private InventoryRepository inventoryRepository; // Assuming a repository for accessing inventory data

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public List<VideoTape> getInventory(Account account) {
        // Retrieve inventory for the given account
        List<VideoTape> inventory = inventoryRepository.getInventoryForAccount(account);
        return new ArrayList<>(inventory);
    }

    public void addVideoTape(Account account, VideoTape videoTape) {
        // Add a video tape to the inventory for the given account
        inventoryRepository.addVideoTapeToAccountInventory(account, videoTape);
    }

    public void removeVideoTape(Account account, VideoTape videoTape) {
        // Remove a video tape from the inventory for the given account
        inventoryRepository.removeVideoTapeFromAccountInventory(account, videoTape);
    }
}
