package bai1;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {
    @Around("""
            execution(* com.example.inventory.service.InventoryService.inspectInventory(..))
            """)
    public Object trackExecutionTime(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long end = System.currentTimeMillis();
        System.out.println(
                "Execution time: " + (end - start) + " ms"
        );

        return result;
    }
}