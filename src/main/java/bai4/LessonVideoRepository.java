package bai4;

import com.example.elearning.entity.LessonVideo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LessonVideoRepository
        extends JpaRepository<LessonVideo, Long> {
}