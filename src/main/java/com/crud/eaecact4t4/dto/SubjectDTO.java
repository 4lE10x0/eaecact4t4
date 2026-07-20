package com.crud.eaecact4t4.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class SubjectDTO {
    @NotBlank
    (message = "El nombre es obligatorio")
    private String name;
    
    @Min(value = 1, message = "Debe tener al menos 1 crédito")
    private Integer credits;
}