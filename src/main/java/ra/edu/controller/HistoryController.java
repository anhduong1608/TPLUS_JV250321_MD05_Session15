package ra.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import ra.edu.model.entity.Exam;
import ra.edu.model.entity.History;
import ra.edu.model.entity.RankDTO;
import ra.edu.service.HistoryService;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/histories")
public class HistoryController {

    @Autowired
    private HistoryService historyService;

    @GetMapping
    public String listHistories(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "5") int size,
            @RequestParam(value = "keyword", required = false) String keyword,
            Model model) {

        Pageable pageable = PageRequest.of(page, size);
        Page<History> historyPage;

        if (keyword != null && !keyword.isEmpty()) {
            historyPage = historyService.findByUsernameContaining(keyword, pageable);
            model.addAttribute("keyword", keyword);
        } else {
            historyPage = historyService.findAll(pageable);
        }

        model.addAttribute("historyPage", historyPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", historyPage.getSize());

        return "history/histories"; // view thymeleaf
    }
    @GetMapping("/rank")
    public String getRank(Model model) {
        List<History> histories = historyService.findAllH();


        Map<Exam, Optional<History>> bestByExam = histories.stream()
                .collect(Collectors.groupingBy(
                        History::getExam, // key = Exam
                        Collectors.maxBy(Comparator.comparingInt(History::getCorrectAnswers))
                ));


        List<RankDTO> ranks = bestByExam.entrySet().stream()
                .map(entry -> {
                    Exam exam = entry.getKey();
                    History best = entry.getValue().orElse(null);
                    return new RankDTO(
                            exam.getTitle(),
                            best != null ? best.getUsername() : "No User",
                            best != null ? best.getCorrectAnswers() : 0
                    );
                })
                .collect(Collectors.toList());

        model.addAttribute("ranks", ranks);
        return "rank/list";
    }

}
