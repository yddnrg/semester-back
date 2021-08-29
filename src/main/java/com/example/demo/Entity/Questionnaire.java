package com.example.demo.Entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.Id;
import java.util.Date;

@Entity
@Data
public class Questionnaire {
    @Id
    private int questionnaireID;
    private int questionnaireType;
    private String userName;
    private String title;
    private int status;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date creationTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date releaseTime;
    private String description;
    private int recycled;
    private boolean isShowed;
    private boolean onlyOnce;
    private boolean showNum;
}
