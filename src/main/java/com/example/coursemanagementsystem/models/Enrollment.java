package com.example.coursemanagementsystem.models;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Setter
@Getter

public class Enrollment {
    private Integer id;
    private String studentName;
    private Integer courseId;
}
