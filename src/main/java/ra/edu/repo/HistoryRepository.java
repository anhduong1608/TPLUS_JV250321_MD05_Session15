package ra.edu.repo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.edu.model.entity.History;

import java.util.List;
@Repository
public interface HistoryRepository extends JpaRepository<History,Long> {
    Page<History> findByUsernameContaining(String keyword, Pageable pageable);

}
