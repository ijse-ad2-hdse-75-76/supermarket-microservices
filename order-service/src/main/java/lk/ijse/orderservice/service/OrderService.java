package lk.ijse.orderservice.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lk.ijse.orderservice.client.InventoryClient;
import lk.ijse.orderservice.dto.StockResponse;
import org.springframework.stereotype.Service;

/**
 * ========================================================
 * Author  : Shamodha Sahan
 * GitHub  : https://github.com/shamodhas
 * Website : https://shamodha.com
 * ========================================================
 * Date    : 12/11/2026 10:34 AM
 * Project : supermarket-microservices
 * ========================================================
 */

@Service
public class OrderService {

    private final InventoryClient inventoryClient;

    public OrderService(InventoryClient inventoryClient) {
        this.inventoryClient = inventoryClient;
    }

    @CircuitBreaker(name = "inventory", fallbackMethod = "stockFallback")
    public StockResponse checkInventoryStock() {
        return inventoryClient.getStickData();
    }

    public StockResponse stockFallback(Throwable throwable) {
//        throwable.getMessage()
        return new StockResponse(0, false);
    }
}
