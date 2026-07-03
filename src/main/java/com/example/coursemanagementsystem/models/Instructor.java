package com.example.coursemanagementsystem.models;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Setter
@Getter
@ToString
public class Instructor {
    private Integer id;
    private String name;
    private String email;
}
