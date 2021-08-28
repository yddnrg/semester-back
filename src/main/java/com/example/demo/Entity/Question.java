package com.example.demo.Entity;

import lombok.Data;
import net.minidev.json.JSONObject;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import java.util.Map;

@Entity
@Data
public class Question {
    @Id
    private int questionID;
    private String questionType;
    private int highScore;
    private int lowScore;
    private String stem="stem";
    private String answer;
    private String fillBlankAnswer;
    private int optionNumber;
    private String questionOption;
    private int formItemId;
    private String label;
    private String defaultValue;
    private boolean required;
    private String placeholder;
    private String regList;
    private boolean showLabel;
    private int span;
    private int score;
    private boolean displayType;
    private int projectKey;
    private int questionSort;
    private String expand;
}
