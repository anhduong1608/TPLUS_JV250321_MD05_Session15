package ra.edu.controller;

import jakarta.validation.Valid;
import org.aspectj.weaver.patterns.TypePatternQuestions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.entity.Exam;
import ra.edu.model.entity.Question;
import ra.edu.service.ExamService;
import ra.edu.service.QuestService;

import java.util.List;

@Controller
@RequestMapping("/questions")
public class QuestionController {
    @Autowired
    QuestService questService;
    @Autowired
    ExamService examService;


    @GetMapping("/exam/{id}")
    public String exam(@PathVariable("id") Long id, @RequestParam(value = "page", defaultValue = "0") int page,
                       @RequestParam(value = "sizePage", defaultValue = "5") int sizePage,
                       Model model) {
        List<Question> questions = questService.findByExamId(id);
        int start = page  * sizePage;
        int end = Math.min(start + sizePage, questions.size());
        List<Question> questions2 = questions.subList(start, end);
        Page<Question> pageQuestions = new PageImpl<>(questions2, PageRequest.of(page,sizePage),questions.size());
        model.addAttribute("questions", pageQuestions);
        model.addAttribute("exam", examService.findById(id));
        model.addAttribute("examId", id);
        return "question/questions";
    }
    @GetMapping("/exam/{examId}/add")
    public String addQuest(@PathVariable("examId")Long examId, Model model) {
        model.addAttribute("exam", examService.findById(examId));
        model.addAttribute("examId", examId);
        Question question = new Question();
        model.addAttribute("question", question);
        return "question/addQuestion";
    }
    @PostMapping("/exam/{examId}/add")
    public String saveQuestion(@PathVariable("examId") Long examId,
                               @ModelAttribute("question") @Valid Question question,
                               BindingResult result,
                               Model model) {
        if (result.hasErrors()) {
            model.addAttribute("examId", examId);
            return "question/addQuestion";
        }


        Exam exam = examService.findById(examId);
        question.setExam(exam);

        questService.save(question);
        return "redirect:/questions/exam/" + examId;
    }
    @GetMapping("/exam/{examId}/edit/{id}")
    public String editQuestionForm(@PathVariable("examId") Long examId,
                                   @PathVariable("id") Long id,
                                   Model model) {
        Question question = questService.findById(id);
        if (question == null) {
            return "redirect:/questions/exam/" + examId;
        }
        model.addAttribute("examId", examId);
        model.addAttribute("question", question);
        return "question/editQuestion";
    }

    @PostMapping("/exam/{examId}/edit/{id}")
    public String updateQuestion(@PathVariable("examId") Long examId,
                                 @PathVariable("id") Long id,
                                 @Valid @ModelAttribute("question") Question question,
                                 BindingResult result,
                                 Model model) {
        if (result.hasErrors()) {
            model.addAttribute("examId", examId);
            return "question/editQuestion";
        }


        Exam exam = examService.findById(examId);
        question.setExam(exam);
        question.setId(id);

        questService.save(question);
        return "redirect:/questions/exam/" + examId;
    }
    @GetMapping("/exam/{examId}/delete/{id}")
    public String deleteQuestion(@PathVariable("examId") Long examId,
                                 @PathVariable("id") Long id) {
        questService.deleteById(id);
        return "redirect:/questions/exam/" + examId;
    }

}
