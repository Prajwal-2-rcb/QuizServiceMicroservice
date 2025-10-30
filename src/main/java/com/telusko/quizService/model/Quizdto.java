package com.telusko.quizService.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Quizdto {
    private String category;
    private int numQ;
    private String title;
}
