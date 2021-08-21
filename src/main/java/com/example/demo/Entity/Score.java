package com.example.demo.Entity;

import com.example.demo.Entity.Question.Question;
import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
@Data
public class Score extends Question {
    @Id
    private int questionID;
    private int questionType;
    private int point;
    private int highScore;
    private int lowScore;
    private String stem;
}
