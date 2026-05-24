package bai1;

import com.example.inventory.entity.InventoryLog;
import com.example.inventory.repository.InventoryLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
@Aspect
@Component
@RequiredArgsConstructor
public class LoggingAspect {
    private final InventoryLogRepository logRepository;

    @AfterReturning("""
            execution(* com.example.inventory.service.InventoryService.stockIn(..))
            && args(sku, quantity, username, role)
            """)
    public void logStockIn(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {

        InventoryLog log = InventoryLog.builder()
                .timestamp(LocalDateTime.now())
                .username(username)
                .action("STOCK_IN")
                .detail(
                        "[%s] - User: %s performed STOCK_IN successfully. Quantity changed: %d"
                                .formatted(
                                        LocalDateTime.now(),
                                        username,
                                        quantity
                                )
                )
                .build();

        logRepository.save(log);
    }

    @AfterReturning("""
            execution(* com.example.inventory.service.InventoryService.stockOut(..))
            && args(sku, quantity, username, role)
            """)
    public void logStockOut(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {

        InventoryLog log = InventoryLog.builder()
                .timestamp(LocalDateTime.now())
                .username(username)
                .action("STOCK_OUT")
                .detail(
                        "[%s] - User: %s performed STOCK_OUT successfully. Quantity changed: %d"
                                .formatted(
                                        LocalDateTime.now(),
                                        username,
                                        quantity
                                )
                )
                .build();

        logRepository.save(log);
    }
}