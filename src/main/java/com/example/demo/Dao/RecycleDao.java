package com.example.demo.Dao;

import com.example.demo.Entity.Question;
import com.example.demo.Entity.Recycle;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;

@Mapper
public interface RecycleDao {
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
