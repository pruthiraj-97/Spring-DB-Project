package com.example.databaseuse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Component;

import com.example.databaseuse.entity.Department;

@Component
public interface DepartmentRepo extends CrudRepository<Department,Long> {
    
}
