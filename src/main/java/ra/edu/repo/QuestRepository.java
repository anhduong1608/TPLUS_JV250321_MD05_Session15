package ra.edu.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.edu.model.entity.Question;

import java.util.List;

@Repository
public interface QuestRepository extends JpaRepository<Question, Long> {
    List<Question> findByExamId(Long examId);
    int countByExamId(Long examId);
}
