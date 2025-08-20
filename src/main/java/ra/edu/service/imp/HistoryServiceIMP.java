package ra.edu.service.imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.edu.model.entity.History;
import ra.edu.repo.HistoryRepository;
import ra.edu.service.HistoryService;

import java.util.List;
import java.util.Optional;

@Service
public class HistoryServiceIMP implements HistoryService {

    @Autowired
    HistoryRepository historyRepository;


    @Override
    public List<History> findAllH() {
        return historyRepository.findAll();
    }

    @Override
    public Page<History> findByUsernameContaining(String keyword, Pageable pageable) {
        return historyRepository.findByUsernameContaining(keyword, pageable);
    }

    @Override
    public Page<History> findAll(Pageable pageable) {
        return historyRepository.findAll(pageable);
    }


    public Optional<History> findById(Long id) {
        return historyRepository.findById(id);
    }


    public History save(History history) {
        return historyRepository.save(history);
    }

    public void deleteById(Long id) {
        historyRepository.deleteById(id);
    }



}
