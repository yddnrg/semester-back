package com.example.demo.Dao;
import com.example.demo.Entity.Question;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

@Mapper
public interface QuestionDao {
    @Options(useGeneratedKeys = false, keyProperty = "questionID", keyColumn = "questionID")
    public void createNewQuestion(Question question);

    public void deleteQuestion(Integer questionID);

    public int countQuestionByProjectKey(String projectKey);

    public int selectBiggestSortByProjectKey(String projectKey);
}
