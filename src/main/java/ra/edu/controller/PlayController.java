package ra.edu.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.entity.Exam;
import ra.edu.model.entity.History;
import ra.edu.model.entity.Question;
import ra.edu.service.ExamService;
import ra.edu.service.HistoryService;
import ra.edu.service.QuestService;


import java.util.List;

@Controller
@RequestMapping("/play")
public class PlayController {

    @Autowired
    private ExamService examService;
    @Autowired
    private QuestService questionService;
    @Autowired
    private HistoryService historyService;

    @PostMapping("/saveInfo")
    public String saveInfo(@RequestParam("username") String username,
                           HttpSession session) {
        session.setAttribute("username", username);

        return "redirect:/home";
    }


    @GetMapping("/exam/{examId}")
    public String playExam(@PathVariable Long examId,
                           @RequestParam(defaultValue = "0") int index,
                           HttpSession session,
                           Model model) {

        Exam exam = examService.findById(examId);
        List<Question> questions = questionService.findByExamId(examId);


        if (index == 0) {
            session.setAttribute("correctAnswers", 0);
            session.setAttribute("wrongAnswers", 0);
        }

        if (index < questions.size()) {
            Question question = questions.get(index);
            model.addAttribute("exam", exam);
            model.addAttribute("question", question);
            model.addAttribute("index", index);
            model.addAttribute("total", questions.size());
            return "play/question";
        } else {

            String username = (String) session.getAttribute("username");
            int correct = (int) session.getAttribute("correctAnswers");
            int wrong = (int) session.getAttribute("wrongAnswers");

            History history = new History();
            history.setUsername(username);
            history.setExam(exam);
            history.setCorrectAnswers(correct);
            history.setWrongAnswer(wrong);
            history.setComplete(true);

            historyService.save(history);

            model.addAttribute("exam", exam);
            model.addAttribute("correct", correct);
            model.addAttribute("wrong", wrong);
            return "play/result"; // view kết quả
        }
    }


    @PostMapping("/exam/{examId}/question/{id}")
    public String answerQuestion(@PathVariable Long examId,
                                 @PathVariable Long id,
                                 @RequestParam("answer") String answer,
                                 @RequestParam("index") int index,
                                 HttpSession session) {
        Question question = questionService.findById(id);


        int correct = (int) session.getAttribute("correctAnswers");
        int wrong = (int) session.getAttribute("wrongAnswers");


        if (question.getAnswerTrue().equals(answer)) {
            correct++;
        } else {
            wrong++;
        }


        session.setAttribute("correctAnswers", correct);
        session.setAttribute("wrongAnswers", wrong);
        int totalQuestions = questionService.countByExamId(examId);



        return "redirect:/play/exam/" + examId + "?index=" + (index + 1);
    }
}
