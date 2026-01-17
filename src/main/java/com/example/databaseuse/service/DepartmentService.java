package com.example.databaseuse.service;
import java.util.*;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.databaseuse.entity.Department;
import com.example.databaseuse.repository.DepartmentRepo;

@Component
public class DepartmentService {
    @Autowired
    // dependency injection
    DepartmentRepo departmentRepo;
    public Department saveDepartment(Department department){
        return departmentRepo.save(department);
    }

    public List<Department> getAllDepartment(){
        Iterable<Department> allDepartments=departmentRepo.findAll();
        List<Department> list=new ArrayList<>();
        for(Department department:allDepartments){
            list.add(department);
        }
        return list;
    }

    public Department getDepartmentById(Long id){
        Department dept = departmentRepo.findById(id)
        .orElse(new Department());
        return dept;
    }

    public String deleteDepartmentById(Long id){
        departmentRepo.deleteById(id);
        return "Department deleted sucessfully";
    }

    public Department updateDepartment(Long id, Department department) {

     Department isExisting = departmentRepo.findById(id)
    .orElseThrow(()-> new RuntimeException("Department not found"));
    
    isExisting.setDepartmentAddress(department.getDepartmentAddress());
    isExisting.setDepartmentCode(department.getDepartmentCode());
    isExisting.setDepartmentName(department.getDepartmentName());

    return departmentRepo.save(isExisting);
}

}
