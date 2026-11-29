package com.Module2_Practice.Practice_Set.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter

@Data
public class EmployeeDTO {
    private Long id;
    private String name;
    private String email;
    private   int age;
    private LocalDateTime localDateTime;
    @JsonProperty("isActive")
    private boolean isActive;

    public EmployeeDTO(){

    }



}
