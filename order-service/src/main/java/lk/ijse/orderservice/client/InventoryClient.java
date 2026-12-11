package lk.ijse.orderservice.client;

import lk.ijse.orderservice.dto.StockResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * ========================================================
 * Author  : Shamodha Sahan
 * GitHub  : https://github.com/shamodhas
 * Website : https://shamodha.com
 * ========================================================
 * Date    : 12/11/2026 10:22 AM
 * Project : supermarket-microservices
 * ========================================================
 */

@FeignClient(name = "inventory-service")
public interface InventoryClient {

    @GetMapping("/api/inventory/stock")
    StockResponse getStickData();
}
