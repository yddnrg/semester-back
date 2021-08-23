package com.example.demo.Service;

import com.example.demo.Entity.Recycle;

import java.util.ArrayList;

public interface RecycleService {
    public ArrayList<Recycle> selectAnswerByQID(int questionnaireID);
}
