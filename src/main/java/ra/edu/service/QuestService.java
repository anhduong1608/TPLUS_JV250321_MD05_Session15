package ra.edu.service;

import ra.edu.model.entity.Question;

import java.util.List;

public interface QuestService {

    List<Question> findAll();
    int countByExamId(Long examId);

    Question findById(Long id);


    Question save(Question question);


    void deleteById(Long id);


    List<Question> findByExamId(Long examId);
}
