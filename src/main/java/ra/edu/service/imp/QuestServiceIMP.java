package ra.edu.service.imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.edu.model.entity.Question;
import ra.edu.repo.ExamRepository;
import ra.edu.repo.QuestRepository;
import ra.edu.service.QuestService;

import java.util.List;

@Service
public class QuestServiceIMP implements QuestService {

    @Autowired
    QuestRepository questRepository;
    @Override
    public void deleteById(Long id) {
        questRepository.deleteById(id);
    }

    @Override
    public List<Question> findAll() {
        return questRepository.findAll();
    }

    @Override
    public int countByExamId(Long examId) {
        return questRepository.countByExamId(examId);
    }

    @Override
    public Question findById(Long id) {
        return questRepository.findById(id).orElse(null);
    }

    @Override
    public Question save(Question question) {
        return questRepository.save(question);
    }

    @Override
    public List<Question> findByExamId(Long examId) {
        return questRepository.findByExamId(examId);
    }
}
