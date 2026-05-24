package bai4;

import com.example.elearning.service.LessonService;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lessons")
@RequiredArgsConstructor
@Validated
public class LessonController {
    private final LessonService lessonService;

    @GetMapping("/watch")
    public String watchLesson(
            @RequestHeader("X-User")
            String username,

            @RequestParam
            @Min(
                    value = 1,
                    message = "Lesson ID must be greater than 0"
            )
            Long lessonId
    ) {

        return lessonService.watchLesson(
                lessonId,
                username
        );
    }
}