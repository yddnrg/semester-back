package com.example.demo.Entity;

import lombok.Data;

@Data
public class PersonalTestAnswer {
    private int id;
    private String topic;
    private String text;
    private String type;
    private String answer;
    private int score;
    private boolean isRequired;
}
