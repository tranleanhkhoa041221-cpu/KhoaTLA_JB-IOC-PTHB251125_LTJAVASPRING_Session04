package ra.edu.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ra.edu.model.CourseStatus;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class CourseCreateRequest {
    private String title;
    private CourseStatus status;
    private Long instructorId;
}
