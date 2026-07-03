package com.example.coursemanagementsystem.models;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Setter
@Getter
@ToString
public class Course {
    private Integer id;
    private String title;
    private String status;
    private Integer instructorId;
}
