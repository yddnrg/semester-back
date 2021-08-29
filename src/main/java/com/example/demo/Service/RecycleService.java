package com.example.demo.Service;

import com.example.demo.Entity.Recycle;

import java.util.ArrayList;

public interface RecycleService {
    public ArrayList<Recycle> selectAnswerByQID(int questionnaireID);

    public void updateTextByQID(int questionID,String text);

    public ArrayList<Recycle> selectQuestionByQuestionnaireID(int questionnaireID);

    public ArrayList<Recycle> selectSinglePersonAnswer(int questionnaireID, String userID);

    public ArrayList<Recycle> selectAnswerExcel(int questionnaireID);

    public void createRecycle(Recycle recycle);

    public void deleteRecord(int questionnaireID, String userID);

    public Recycle doRecord(int questionnaireID, String userID, int questionID);

    public void updateTestRecord(String text, int questionnaireID, String userID, int questionID);

    public int peopleNumber(int questionnaireID);

    public void delete(int questionnaireID);

}
