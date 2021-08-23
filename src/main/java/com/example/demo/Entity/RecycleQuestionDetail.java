package com.example.demo.Entity;

import lombok.Data;

import javax.persistence.Entity;
import java.util.ArrayList;
import java.util.Date;

@Data
public class RecycleQuestionDetail {
    private String userID;
    private Date answerTime;
    private String text;
}
