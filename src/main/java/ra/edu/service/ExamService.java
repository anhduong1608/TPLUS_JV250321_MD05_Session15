package ra.edu.service;

import org.springframework.data.domain.Page;
import ra.edu.model.entity.Exam;

import org.springframework.data.domain.Pageable;
import java.util.List;

public interface ExamService {
    List<Exam> findAll();
    Exam findById(Long id);
    Exam save(Exam exam);
    void deleteById(Long id);
    public Page<Exam> findAll(String keyword, Pageable pageable);

}
