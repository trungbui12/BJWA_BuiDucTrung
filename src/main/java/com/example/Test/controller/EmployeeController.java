package com.example.Test.controller;

import com.example.Test.entity.Employee;
import com.example.Test.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/")
    public String index(Model model,
                        @RequestParam(value = "keyword", required = false) String keyword) {

        model.addAttribute("employee", new Employee());

        if (keyword != null && !keyword.isEmpty()) {
            model.addAttribute("listEmployees",
                    employeeService.searchEmployee(keyword));
        } else {
            model.addAttribute("listEmployees",
                    employeeService.getAllEmployees());
        }

        return "index";
    }

    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute Employee employee) {
        employeeService.saveEmployee(employee);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editEmployee(@PathVariable Long id, Model model) {

        Employee employee = employeeService.getEmployeeById(id);

        model.addAttribute("employee", employee);
        model.addAttribute("listEmployees",
                employeeService.getAllEmployees());

        return "index";
    }

    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return "redirect:/";
    }
}