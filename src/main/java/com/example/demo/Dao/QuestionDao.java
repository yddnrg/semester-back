package com.example.demo.Dao;
import com.example.demo.Entity.Question;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

import java.util.ArrayList;
import java.util.Arrays;

@Mapper
public interface QuestionDao {
    @Options(useGeneratedKeys = false, keyProperty = "questionID", keyColumn = "questionID")
    public void createNewQuestion(Question question);

    public void deleteQuestion(Integer questionID);

    public int countQuestionByProjectKey(String projectKey);

    public int selectBiggestSortByProjectKey(String projectKey);

    public Question selectQuestionByQuestionID(int questionID);

    public void updateQuestionSort(int questionID, int questionSort);

    public void updateQuestionInformation(String answer, String fillBlankAnswer, int highScore, int lowScore,
                                          int optionNumber, String questionOption, int questionType, String stem,
                                          int formItemId, String label, String defaultValue,
                                          boolean required, String placeholder, String regList, boolean showLabel,
                                          int span, boolean displayType, String projectKey, int questionSort, String expand);
    public ArrayList<Question> selectQuestionByProjectKey(String projectKey);
}
