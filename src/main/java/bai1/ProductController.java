package bai1;

import com.example.inventory.dto.StockRequestDTO;
import com.example.inventory.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final InventoryService inventoryService;

    @PostMapping("/stock-in")
    public String stockIn(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequestDTO request
    ) {

        inventoryService.stockIn(
                request.getSku(),
                request.getQuantity(),
                username,
                role
        );

        return "Stock in successful";
    }

    @PostMapping("/stock-out")
    public String stockOut(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequestDTO request
    ) {

        inventoryService.stockOut(
                request.getSku(),
                request.getQuantity(),
                username,
                role
        );

        return "Stock out successful";
    }

    @GetMapping("/inspect")
    public String inspect(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {

        return inventoryService.inspectInventory(
                username,
                role
        );
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(
            @PathVariable Long id,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {
        inventoryService.deleteProduct(
                id,
                username,
                role
        );
        return "Deleted successfully";
    }
}