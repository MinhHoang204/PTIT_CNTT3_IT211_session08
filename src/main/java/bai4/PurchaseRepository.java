package bai4;

import org.springframework.stereotype.Repository;

@Repository
public class PurchaseRepository {
    public boolean hasPurchased(
            String username,
            Long courseId
    ) {

        return "premiumUser".equals(username);
    }
}