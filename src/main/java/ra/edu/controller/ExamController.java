package ra.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ra.edu.model.entity.Exam;
import ra.edu.service.ExamService;



@Controller
@RequestMapping("/exams")
public class ExamController {
    @Autowired
    ExamService examService;

    @GetMapping
    public String index(Model  model) {
        model.addAttribute("exams",examService.findAll());
        return "exam/exams";
    }
    @GetMapping("/add")
    public String add( Model  model) {
        model.addAttribute("exam",new Exam());
        return "exam/add";
    }
    @PostMapping("/add")
    public String add(@ModelAttribute("exam") Exam exam,Model  model) {
        examService.save(exam);
        model.addAttribute("success","add success");
        return "redirect:/exams";
    }
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id")Long id, Model  model) {
        model.addAttribute("exam",examService.findById(id));
        return "exam/edit";
    }
    @PostMapping("/edit")
    public String edit(@ModelAttribute("exam") Exam exam, Model  model, RedirectAttributes redirectAttributes) {
        examService.save(exam);
        redirectAttributes.addFlashAttribute("success","edit success");
        return "redirect:/exams";
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id")Long id, Model  model,RedirectAttributes redirectAttributes) {
        examService.deleteById(id);
        redirectAttributes.addFlashAttribute("success","delete success");
        return "redirect:/exams";
    }
    @GetMapping("/home")
    public String home(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(required = false) String keyword,
            Model model) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Exam> exams = examService.findAll(keyword, pageable);

        model.addAttribute("exams", exams);
        model.addAttribute("keyword", keyword);

        return "exam/home";
    }


}
