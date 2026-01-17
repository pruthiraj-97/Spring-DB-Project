package com.example.databaseuse.controler;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.databaseuse.entity.Department;
import com.example.databaseuse.service.DepartmentService;

@RestController
@RequestMapping(path="/api/v1/department")
public class departmentControler {

    @Autowired
    DepartmentService departmentService;
    //post department
    @PostMapping("/save") // done
    public Department saveDepartment(@RequestBody Department department){
             return departmentService.saveDepartment(department);
    }

    @GetMapping("/getall")
    public List<Department> getAllDepartment(){
        return departmentService.getAllDepartment();
    }

    @GetMapping("/{id}")
    public Department getDepartmentId(@PathVariable("id") Long id){
        return departmentService.getDepartmentById(id);
    }

    @DeleteMapping("/remove/{id}")
    public String deleteDepartmentById(@PathVariable("id") Long id){
        String result=departmentService.deleteDepartmentById(id);
        return result;
    }

    @PutMapping("/update/{id}")
    public Department updateDepartmentById(@PathVariable("id") Long id,
    @RequestBody Department department){
        return departmentService.updateDepartment(id, department);
    }
}
