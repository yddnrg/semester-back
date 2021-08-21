package com.example.demo.Controller;

import com.example.demo.Entity.Questionnaire;
import com.example.demo.Service.QuestionnaireService;
import com.example.demo.Vo.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin
public class QuestionnaireController {
    @Autowired
    private QuestionnaireService questionnaireService;

    private int questionnaireID=0;

    @PostMapping("/api/createQuestionnaire")
    public Response createQuestionnaire(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Response response = null;
        Questionnaire questionnaire = new Questionnaire();
        int QuestionnaireType = Integer.parseInt((String)reMap.get("questionnaireType"));
        String Title = (String) reMap.get("title");
        String Description = (String) reMap.get("description");

        try {
            if(Title.isEmpty()){
                response = Response.createByErrorMessage("未设置标题");
            }
            else{
                    questionnaire.setQuestionnaireID(++questionnaireID);
                    questionnaire.setQuestionnaireType(QuestionnaireType);
                    questionnaire.setTitle(Title);
                    questionnaire.setDescription(Description);
                    questionnaire.setCreationTime(new Date());
                    questionnaireService.createQuestionnaire(questionnaire);
                    response = Response.createBySuccessMessage("成功创建问卷");

            }
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

}
