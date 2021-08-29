package com.example.demo.Service.Impl;

import com.example.demo.Dao.RecycleDao;
import com.example.demo.Entity.Recycle;
import com.example.demo.Service.RecycleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class RecycleServiceImpl implements RecycleService {
    @Autowired
    RecycleDao recycleDao;
    @Override
    public ArrayList<Recycle> selectAnswerByQID(int questionnaireID) {
        try{
            return recycleDao.selectAnswerByQID(questionnaireID);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public void updateTextByQID(int questionID,String text) {
        try {
            recycleDao.updateTextByQID(questionID,text);
        }catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public ArrayList<Recycle> selectQuestionByQuestionnaireID(int questionnaireID) {
        try{
            return recycleDao.selectQuestionByQuestionnaireID(questionnaireID);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public ArrayList<Recycle> selectSinglePersonAnswer(int questionnaireID, String userID) {
        try{
            return recycleDao.selectSinglePersonAnswer(questionnaireID,userID);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public ArrayList<Recycle> selectAnswerExcel(int questionnaireID) {
        try {
            return recycleDao.selectAnswerExcel(questionnaireID);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public void createRecycle(Recycle recycle) {
        try {
            recycleDao.createRecycle(recycle);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteRecord(int questionnaireID, String userID) {
        try {
            recycleDao.deleteRecord(questionnaireID, userID);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Recycle doRecord(int questionnaireID, String userID, int questionID) {
        try {
            return recycleDao.doRecord(questionnaireID,userID,questionID);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void updateTestRecord(String text, int questionnaireID, String userID, int questionID) {
        try {
            recycleDao.updateTestRecord(text, questionnaireID,userID,questionID);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public int peopleNumber(int questionnaireID) {
        try {
            return recycleDao.peopleNumber(questionnaireID);
        } catch (Exception e) {
            e.printStackTrace();
        } return -1;
    }

    @Override
    public void delete(int questionnaireID) {
        try {
            recycleDao.delete(questionnaireID);
        }  catch (Exception e) {
            e.printStackTrace();
        }
    }
}
