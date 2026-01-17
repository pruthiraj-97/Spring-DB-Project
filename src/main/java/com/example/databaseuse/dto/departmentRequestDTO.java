package com.example.databaseuse.dto;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class departmentRequestDTO {
    Long departmentId;
    String departmentName;
    String departmentAddress;
    String departmentCode;
}
