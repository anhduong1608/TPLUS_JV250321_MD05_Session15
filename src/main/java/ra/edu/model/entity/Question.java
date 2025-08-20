package ra.edu.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import ra.edu.model.entity.Exam;

@Entity
@Table(name = "questions")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "exam_id", nullable = false)
    private Exam exam;

    @NotBlank(message = "Nội dung câu hỏi không được để trống")
    @Size(max = 500, message = "Nội dung câu hỏi tối đa 500 ký tự")
    @Column(nullable = false, length = 500)
    private String content;

    @NotBlank(message = "Đáp án A không được để trống")
    @Column(nullable = false)
    private String answerA;

    @NotBlank(message = "Đáp án B không được để trống")
    @Column(nullable = false)
    private String answerB;

    @NotBlank(message = "Đáp án C không được để trống")
    @Column(nullable = false)
    private String answerC;

    @NotBlank(message = "Đáp án D không được để trống")
    @Column(nullable = false)
    private String answerD;

    @NotBlank(message = "Đáp án đúng không được để trống")
    @Column(nullable = false)
    private String answerTrue;
}
