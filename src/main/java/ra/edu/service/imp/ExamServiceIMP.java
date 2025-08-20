package ra.edu.service.imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import ra.edu.model.entity.Exam;
import ra.edu.repo.ExamRepository;
import ra.edu.service.ExamService;

import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class ExamServiceIMP implements ExamService {
    @Autowired
    ExamRepository examRepository;

    @Override
    public void deleteById(Long id) {
        examRepository.deleteById(id);
    }

    @Override
    public Page<Exam> findAll(String keyword, Pageable pageable) {
        if (keyword == null) {
           return examRepository.findAll( pageable);
        }else {
            return examRepository.findByTitleContainingIgnoreCase(keyword, pageable);
        }
    }


    @Override
    public List<Exam> findAll() {
        return examRepository.findAll();
    }

    @Override
    public Exam findById(Long id) {
        return examRepository.findById(id).orElse(null);
    }

    @Override
    public Exam save(Exam exam) {
        return examRepository.save(exam);
    }
}
