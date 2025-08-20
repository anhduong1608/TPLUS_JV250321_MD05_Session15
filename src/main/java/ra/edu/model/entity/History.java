package ra.edu.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "histories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class History {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    @ManyToOne
    @JoinColumn(name = "exam_id", nullable = false)
    private Exam exam;
    private int correctAnswers;
    private int wrongAnswer;

    private boolean complete;
}
