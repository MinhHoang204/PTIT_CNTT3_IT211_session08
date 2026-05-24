package bai2;

import com.example.airline.entity.ErrorLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ErrorLogRepository
        extends JpaRepository<ErrorLog, Long> {
}