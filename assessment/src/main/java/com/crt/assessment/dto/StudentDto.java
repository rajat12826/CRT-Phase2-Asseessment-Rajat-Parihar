package com.crt.assessment.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class StudentDto {
    @NotBlank(message = "Name must not be blank")
    private String name;
    
    @Min(value = 18, message = "Age must be 18 or above")
    private int age;
}
