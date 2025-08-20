package ra.edu.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "exams")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Exam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Size(min = 2, max = 150, message = "Title phải từ 2-150 ký tự")
    @Column(nullable = false, length = 150)
    private String title;

    @Size(max = 500, message = "Description không vượt quá 500 ký tự")
    @Column(length = 500)
    private String description;
}