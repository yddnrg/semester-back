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
import java.util.*;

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
        //int questionnaireID = (int) reMap.get("questionnaireID");//?
        int questionnaireID = Integer.parseInt((String) reMap.get("questionnaireID"));
        Map<String, Object> map = new HashMap<>();
        System.out.println(questionnaireID);
        try{
            Questionnaire questionnaire = questionnaireService.selectQuestionnaireByQuestionnaireID(questionnaireID);

            map.put("id",questionnaireID);
            map.put("title",questionnaire.getTitle());

//            map.put("questions",questionList);
            List<RecycleQuestion> questionList = new ArrayList<>();
            List<Recycle> recycleList = new ArrayList<>();
            recycleList = recycleService.selectAnswerByQID(questionnaireID);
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
                    if(type) {      //初始化Data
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
            Map<String, Object> returnMap = new HashMap<>();
            returnMap.put("questionnaire", map);
            response = Response.createBySuccess("questionnaire",returnMap);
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

    @PostMapping("/api/questionnaire/personal_answer")
    public Response singlePersonAnswer(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        int questionnaireID = Integer.parseInt((String) reMap.get("questionnaireID"));
        Map<String, Object> map = new HashMap<>();
        String userID = (String) reMap.get("userID");
        try {
            List<PersonalAnswer> questionList = new ArrayList<>();
            ArrayList<Recycle> record = recycleService.selectSinglePersonAnswer(questionnaireID,userID);
            Date time = new Date();
            for(Recycle tem : record) {
                time = tem.getAnswerTime();
                PersonalAnswer question = new PersonalAnswer();
                question.setId(tem.getQuestionPosition());
                question.setType(questionService.selectQuestionByQuestionID(tem.getQuestionID()).getQuestionType());
                question.setTopic(questionService.selectQuestionByQuestionID(tem.getQuestionID()).getLabel());
                question.setText(tem.getText());
                questionList.add(question);
            }
            map.put("qid",questionnaireID);
            map.put("id",userID);
            map.put("time",time);                                       //目前是最后一题作答时间
            map.put("questions",questionList);
            response = Response.createBySuccess("personal",map);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/questionnaire/trans_excel")
    public Response transExcel(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        Map<String, Object> map = new HashMap<>();
        Map<String, Object> returnMap = new HashMap<>();
        Map<String, String> jsonField = new HashMap<>();
        int questionnaireID = (int) reMap.get("questionnaireID");
        try {
            List<Map<String, Object>> jsonData = new ArrayList<>();
            List<Recycle> recycleList = new ArrayList<>();
            recycleList = recycleService.selectAnswerByQID(questionnaireID);
            ArrayList<String> questionSerial = new ArrayList<>();
            int lastPosition = -1;          //jsonField
            for(Recycle tem : recycleList) {
                if(tem.getQuestionPosition()!=lastPosition) {
                    questionSerial.add(Integer.toString(tem.getQuestionPosition()));
                    lastPosition = tem.getQuestionPosition();
                }
            }
            jsonField.put("序号","id");
            jsonField.put("时间","time");
            for(String tem : questionSerial) {
                jsonField.put(tem, "q"+tem);
            }
            returnMap.put("jsonField", jsonField);
            ArrayList<Recycle> recycles = recycleService.selectAnswerExcel(questionnaireID);
            Map<String, Object> personMap = new HashMap<>();
            String currentID = "";
            int currentIDCount = 0;
            for(Recycle tem : recycles) {
                if(!tem.getUserID().equals(currentID)) {        //下一个人
                    if(!currentID.equals("")) {
                        jsonData.add(personMap);
                    }
                    currentIDCount +=1;
                    personMap = new HashMap<>();
                    personMap.put("id", currentIDCount);
                    personMap.put("time", tem.getAnswerTime());                 //目前time保存的是第一题的作答时间
                    currentID = tem.getUserID();
                }
                personMap.put("q"+Integer.toString(tem.getQuestionPosition()),tem.getText());
            }
            jsonData.add(personMap);
            returnMap.put("jsonData",jsonData);
            map.put("jsonExcel", returnMap);
            response = Response.createBySuccess("jsonExcel", map);
        }catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;


    }
}
