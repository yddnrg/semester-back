package com.example.demo.Entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.aspectj.weaver.patterns.TypePatternQuestions;

import javax.persistence.Entity;
import javax.persistence.Id;
import java.awt.geom.QuadCurve2D;
import java.util.Date;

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