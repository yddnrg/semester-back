package com.example.demo.Entity;

import lombok.Data;

import java.util.ArrayList;

@Data
public class RecycleQuestion {
    private String type;
    private String topic;
    private int questionPosition;
    private boolean popup = false;

    private String showType = "table";
    private ArrayList<String> xData;
    private ArrayList<Integer> Data;
    private int answerNumber;
    private boolean must = false;

    private ArrayList<RecycleQuestionDetail> detailList;
}
