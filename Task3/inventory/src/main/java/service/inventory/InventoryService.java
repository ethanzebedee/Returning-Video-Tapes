package service.inventory;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import org.springframework.core.io.ClassPathResource;

import com.fasterxml.jackson.databind.ObjectMapper;

import service.core.VideoTape;

public class InventoryService {

    private Map<String, HashSet<VideoTape>> inventoryData = new HashMap<>();

    public InventoryService() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream inputStream = new ClassPathResource("inventory.json").getInputStream();
            JSONAccountData[] accountData = mapper.readValue(inputStream, JSONAccountData[].class);

            for (JSONAccountData data : accountData) {
                this.inventoryData.put(data.username, data.videoTapes);
            }
        } catch (IOException e) {
            System.err.println("Failed to instanciate InventoryService");
            e.printStackTrace();
            System.exit(1);
        }
    }

    // Retrieve inventory for the given account
    public List<VideoTape> getInventory(String username) {
        HashSet<VideoTape> tapes = this.inventoryData.get(username);

        if (tapes == null) {
            return new ArrayList<>();
        }

        return new ArrayList<>(tapes);
    }

    // Add a video tape to the inventory for the given account
    public void addVideoTape(String username, VideoTape videoTape) {
        HashSet<VideoTape> tapes = this.inventoryData.getOrDefault(username, new HashSet<>());

        tapes.add(videoTape);
        this.inventoryData.put(username, tapes);
    }

    // Remove a video tape from the inventory for the given account
    public void removeVideoTape(String username, VideoTape videoTape) {
        this.inventoryData.get(username).remove(videoTape);
    }

    private static class JSONAccountData {
        public String username;
        public HashSet<VideoTape> videoTapes;

        public JSONAccountData() {
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public void setVideoTapes(HashSet<VideoTape> tapes) {
            this.videoTapes = tapes;
        }
    }
}
