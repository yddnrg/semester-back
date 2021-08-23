package com.example.demo.Controller;

import com.example.demo.Dao.RecycleDao;
import com.example.demo.Entity.Questionnaire;
import com.example.demo.Entity.Recycle;
import com.example.demo.Entity.RecycleQuestion;
import com.example.demo.Service.QuestionnaireService;
import com.example.demo.Service.RecycleService;
import com.example.demo.Vo.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class RecycleController {

    @Autowired
    private QuestionnaireService questionnaireService;

    @Autowired
    private RecycleService recycleService;
    @PostMapping("/api/questionnaire/recycle")
    public Response recycleQuestionnaire(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        String questionnaireID = (String) reMap.get("questionnaireID");
        Map<String, Object> map = new HashMap<>();
        int qnaireID = Integer.parseInt(questionnaireID);
        try{
            Questionnaire questionnaire = questionnaireService.selectQuestionnaireByQuestionnaireID(qnaireID);
            map.put("id",Integer.toString(questionnaire.getQuestionnaireID()));
            map.put("title",questionnaire.getTitle());

//            map.put("questionList",questionList);
            List<RecycleQuestion> questionList = new ArrayList<>();
            List<Recycle> recycleList = new ArrayList<>();
            recycleList =
            for(Recycle tem : recycleList) {

            }

        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;



    }
}
