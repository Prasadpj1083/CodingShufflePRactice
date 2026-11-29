package com.Module2_Practice.Practice_Set.Entity;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Data
@Entity
@Table(name ="Employee")
public class EmployeeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String name;
    private String email;
    private   int age;
    private LocalDateTime localDateTime;
    @JsonProperty("isActive")
    private boolean isActive;

    public EmployeeEntity(){

    }

}
