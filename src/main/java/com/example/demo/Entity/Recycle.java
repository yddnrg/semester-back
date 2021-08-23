package com.example.demo.Entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import javax.persistence.Entity;
import java.util.Date;

@Entity
@Data
public class Recycle {
    private int questionnaireID;
    private int questionID;
    private String userID;
    private int questionPosition;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date answerTime;
    private String text;
}
