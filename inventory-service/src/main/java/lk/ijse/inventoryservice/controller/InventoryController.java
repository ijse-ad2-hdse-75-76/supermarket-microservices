package lk.ijse.inventoryservice.controller;

import lk.ijse.inventoryservice.dto.StockResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * ========================================================
 * Author  : Shamodha Sahan
 * GitHub  : https://github.com/shamodhas
 * Website : https://shamodha.com
 * ========================================================
 * Date    : 12/11/2026 9:56 AM
 * Project : supermarket-microservices
 * ========================================================
 */

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @GetMapping
    public ResponseEntity<String> getStatus() {
        return ResponseEntity.ok("Inventory Service is running");
    }

    @GetMapping("/stock")
    public ResponseEntity<StockResponse> getStockData() {
        return ResponseEntity.ok(
                new StockResponse(50, true)
        );
    }
}
