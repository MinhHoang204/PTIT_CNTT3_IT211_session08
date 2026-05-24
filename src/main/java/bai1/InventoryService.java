package bai1;

import com.example.inventory.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InventoryService {
    private final ProductRepository productRepository;

    @Transactional
    public void stockIn(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {

        int updated = productRepository.stockIn(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException("Product not found");
        }
    }

    @Transactional
    public void stockOut(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {

        int updated = productRepository.stockOut(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException(
                    "Insufficient stock or product not found"
            );
        }
    }

    public void deleteProduct(
            Long id,
            String username,
            String role
    ) {
        productRepository.deleteById(id);
    }

    public String inspectInventory(
            String username,
            String role
    ) {

        try {
            Thread.sleep(500);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return "Inventory inspected successfully";
    }
}