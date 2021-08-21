package com.example.demo.Entity.Question;

import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
@Data
public class Choice extends Question {
    @Id
    private int questionID;
    private int questionType;
    private int optionNumber;
    private String stem;
    private String questionOption;
    private String answer;
}