package service.inventory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import service.core.Account;
import service.core.VideoTape;

public class InventoryRepository {

    private Map<Account, List<VideoTape>> inventoryData; // In-memory storage for simplicity

    public InventoryRepository() {
        this.inventoryData = new HashMap<>();
    }

    public List<VideoTape> getInventoryForAccount(Account account) {
        return inventoryData.getOrDefault(account, new ArrayList<>());
    }

    public void addVideoTapeToAccountInventory(Account account, VideoTape videoTape) {
        inventoryData.computeIfAbsent(account, k -> new ArrayList<>()).add(videoTape);
    }

    public void removeVideoTapeFromAccountInventory(Account account, VideoTape videoTape) {
        List<VideoTape> inventory = inventoryData.get(account);
        if (inventory != null) {
            inventory.remove(videoTape);
        }
    }
}
