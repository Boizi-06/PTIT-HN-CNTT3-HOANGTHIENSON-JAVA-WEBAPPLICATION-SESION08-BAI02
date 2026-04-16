package ss08.javaweb.it210_ss08_02.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import ss08.javaweb.it210_ss08_02.model.dto.EmployeeDto;

@Controller
public class EmployeeController {

    @PostMapping("hr/add-employee")
    public String saveEmployee(
            @Valid @ModelAttribute("employee") EmployeeDto employee,
            BindingResult bindingResult,
            Model model){
        if(bindingResult.hasErrors()){
            return "employee-form";
        }
        return "redirect:/hr/sucess";
    }
    @GetMapping("hr/add-employee")
    public String showForm(Model model) {
        model.addAttribute("employee", new EmployeeDto());
        return "employee-form";
    }
}
/*
Loi o thu tu tham so
Quy tac bat buoc trong Spring
BindingResult phai dung ngay sau obj duoc validate (@Valid)
 */