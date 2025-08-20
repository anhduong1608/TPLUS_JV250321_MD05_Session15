package ra.edu.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ra.edu.model.entity.History;

import java.util.List;
import java.util.Optional;

public interface HistoryService {

    List<History>  findAllH();

    Page<History> findByUsernameContaining(String keyword, Pageable pageable);
    Page<History> findAll(Pageable pageable);

    public Optional<History> findById(Long id) ;


    public History save(History history) ;


    public void deleteById(Long id) ;



}
