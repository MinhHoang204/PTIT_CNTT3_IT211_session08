package bai4;

import com.example.elearning.entity.LessonVideo;
import com.example.elearning.exception.AccessDeniedException;
import com.example.elearning.exception.ResourceNotFoundException;
import com.example.elearning.repository.LessonVideoRepository;
import com.example.elearning.repository.PurchaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LessonService {
    private final LessonVideoRepository lessonVideoRepository;

    private final PurchaseRepository purchaseRepository;

    public String watchLesson(
            Long lessonId,
            String username
    ) {

        LessonVideo lesson = lessonVideoRepository
                .findById(lessonId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Lesson video not found."
                        ));

        if (!lesson.getIsFree()) {

            boolean purchased =
                    purchaseRepository.hasPurchased(
                            username,
                            lesson.getCourseId()
                    );

            if (!purchased) {
                throw new AccessDeniedException(
                        "You have not purchased this course yet."
                );
            }
        }

        return lesson.getVideoUrl();
    }
}