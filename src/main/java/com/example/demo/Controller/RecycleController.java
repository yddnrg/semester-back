package com.example.demo.Controller;

import com.example.demo.Dao.RecycleDao;
import com.example.demo.Entity.*;
import com.example.demo.Service.QuestionService;
import com.example.demo.Service.QuestionnaireService;
import com.example.demo.Service.RecycleService;
import com.example.demo.Util.ExpandUtil;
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
    private QuestionService questionService;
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

//            map.put("questions",questionList);
            List<RecycleQuestion> questionList = new ArrayList<>();
            List<Recycle> recycleList = new ArrayList<>();
            recycleList = recycleService.selectAnswerByQID(qnaireID);
            RecycleQuestion recycleQuestion = new RecycleQuestion();
            ArrayList<RecycleQuestionDetail> detailList = new ArrayList<>();
            ArrayList<Integer> data = new ArrayList<>();
            RecycleQuestionDetail recycleQuestionDetail;
            int currentPosition = -1;
            int answerNumber = 0;
            for(Recycle tem : recycleList) {
                recycleQuestionDetail = new RecycleQuestionDetail();
                if(tem.getQuestionPosition()!=currentPosition) {
                    Question question = questionService.selectQuestionByQuestionID(tem.getQuestionID());
                    System.out.println("----"+tem.getQuestionID());
                    // put

                    recycleQuestion.setDetailList(detailList);
                    recycleQuestion.setData(data);
                    recycleQuestion.setAnswerNumber(answerNumber);
                    if(currentPosition !=-1)
                    questionList.add(recycleQuestion);
                    // init
                    recycleQuestion = new RecycleQuestion();
                    detailList = new ArrayList<>();
                    data = new ArrayList<>();
                    answerNumber = 0;
                    recycleQuestion.setId(tem.getQuestionID());
                    recycleQuestion.setTopic(question.getLabel());
                    recycleQuestion.setType(question.getQuestionType());
                    boolean type = (question.getQuestionType().equals("RADIO"))
                            ||(question.getQuestionType().equals("CHECKBOX"))||(question.getQuestionType().equals("SELECT"));
                    if(type) {
                        System.out.println(question.getExpand());
                        ArrayList<String> xData = ExpandUtil.getOptions(question.getExpand());
                        recycleQuestion.setXData(xData);
                        for(int i=0;i<xData.size();i++) {
                            data.add(0);
                        }
                    }
                    currentPosition = tem.getQuestionPosition();
                }
                recycleQuestionDetail.setUserID(tem.getUserID());
                recycleQuestionDetail.setAnswerTime(tem.getAnswerTime());
                recycleQuestionDetail.setText(tem.getText());
                detailList.add(recycleQuestionDetail);
                answerNumber += 1;
                if(recycleQuestion.getXData()!=null) {
                    String[] ss = tem.getText().split("\\s+");
                    for(String s : ss) {
                        for(int i=0;i<recycleQuestion.getXData().size();i++) {
                            if(s.equals(recycleQuestion.getXData().get(i))) {
                                int previously = data.get(i);
                                data.set(i,previously+1);
                            }
                        }
                    }
                }
            }
            recycleQuestion.setDetailList(detailList);
            recycleQuestion.setData(data);
            recycleQuestion.setAnswerNumber(answerNumber);
            questionList.add(recycleQuestion);
            map.put("questions",questionList);
            response = Response.createBySuccess("questionnaire",map);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/fillQuestionnaire")
    public Response fillQuestionnaire(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        int questionnaireID = Integer.parseInt((String) reMap.get("questionnaireID"));
        try {
            List<Recycle> recycleList = new ArrayList<>();
            recycleList=recycleService.selectQuestionByQuestionnaireID(questionnaireID);
            for(Recycle tem : recycleList) {
                String text = (String) reMap.get("text");
                recycleService.updateTextByQID(tem.getQuestionID(),text);
            }
            response = Response.createBySuccessMessage("成功填写问卷");
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }
}
