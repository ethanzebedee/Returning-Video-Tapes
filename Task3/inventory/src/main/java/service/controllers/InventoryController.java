package service.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import service.core.VideoTape;
import service.inventory.InventoryService;

@RestController
@RequestMapping("/inventory")
public class InventoryController {
    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    /*
     * GET /inventory/{username}
     * 
     * Get inventory of a particular user
     */
    @GetMapping("/{username}")
    public ResponseEntity<List<VideoTape>> getInventory(@PathVariable String username) {
        List<VideoTape> inventory = inventoryService.getInventory(username);
        return ResponseEntity.ok(inventory);
    }

    /*
     * POST /inventory/{username}
     * 
     * Add a VideoTape to a user's inventory.
     * Body: VideoTape as JSON
     */
    @PostMapping("/{username}")
    public ResponseEntity<?> addVideoTape(@PathVariable String username, @RequestBody VideoTape videoTape) {
        inventoryService.addVideoTape(username, videoTape);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    /*
     * DELETE /inventory/{username}
     * 
     * Delete a VideoTape from a user's inventory
     * 
     */
    @DeleteMapping("/{username}")
    public ResponseEntity<?> removeVideoTape(@PathVariable String username, @RequestBody VideoTape videoTape) {
        inventoryService.removeVideoTape(username, videoTape);
        return ResponseEntity.ok().build();
    }
}