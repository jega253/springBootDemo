package com.example.SpringDemo.Controller;

import com.example.SpringDemo.Entity.Employees;
import com.example.SpringDemo.Repo.EmployeesRepo;
import com.example.SpringDemo.Service.EmployeeService;
import com.example.SpringDemo.searchFilter.SearchFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/hello")
public class HelloWorldController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private EmployeesRepo employeesRepo;

    @PostMapping ("/saveEmployee")
    public  String login(@ModelAttribute Employees employees){
        System.out.println("employees = " + employees);
        return "EmployeeSave";
    }

    @GetMapping ("/getEmployeeDetailsWithSalaries/{empId}")
    @ResponseBody
    public ResponseEntity<?> getEmployee(@PathVariable(name = "empId") Integer empId){
        return ResponseEntity.ok(employeeService.getEmployeeById(empId) );
    }


    @PostMapping("/searchEmployees")
    public ResponseEntity<?> getEmployeeWithFilter(@RequestBody List<SearchFilter> searchFilters,
    @RequestParam(defaultValue = "0") int page,
    @RequestParam(defaultValue = "5") int size,
    @RequestParam(defaultValue = "employeeId") String sortBy,
    @RequestParam(defaultValue = "true") boolean ascending
    ){

        Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        return ResponseEntity.ok(employeeService.getEmployeeWithFilters(searchFilters, PageRequest.of(page, size, sort)));
    }







    @GetMapping("/print")
    public String Hello(Model model,@RequestParam Integer id,@RequestParam String name){
//        Employees employees = employeeService.getEmployeeById(id);
//
//            employees.setFirstName(name);


//        employeeService.deleteEmployee(id);
         String status = employeeService.saveEmployee(new Employees()) ? "success":"failed";
//         employees1.setPassword("Test");
        model.addAttribute("status", status);
        return "hello";
    }





}
