package com.example.demo.Controller;

import com.example.demo.Dao.RecycleDao;
import com.example.demo.Entity.*;
import com.example.demo.Service.QuestionService;
import com.example.demo.Service.QuestionnaireService;
import com.example.demo.Service.RecycleService;
import com.example.demo.Service.UserService;
import com.example.demo.Util.ExpandUtil;
import com.example.demo.Util.JudgeUtil;
import com.example.demo.Util.QuestionTypeUtil;
import com.example.demo.Util.SecretKeyUtil;
import com.example.demo.Vo.Response;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@RestController
public class RecycleController {

    @Autowired
    private QuestionnaireService questionnaireService;

    @Autowired
    private QuestionService questionService;
    @Autowired
    private RecycleService recycleService;
    @Autowired
    private UserService userService;
    SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    QuestionTypeUtil questionTypeUtil = new QuestionTypeUtil();
    @PostMapping("/api/questionnaire/recycle")
    public Response recycleQuestionnaire(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        //int questionnaireID = (int) reMap.get("questionnaireID");//?
        int questionnaireID = Integer.parseInt((String) reMap.get("questionnaireID"));
        Map<String, Object> map = new HashMap<>();
        System.out.println(questionnaireID);
        questionTypeUtil.setTransType(new HashMap<>());
        int number = 0;
        try{
            Questionnaire questionnaire = questionnaireService.selectQuestionnaireByQuestionnaireID(questionnaireID);

            map.put("id",questionnaireID);
            map.put("title",questionnaire.getTitle());

//            map.put("questions",questionList);
            List<RecycleQuestion> questionList = new ArrayList<>();
            List<Recycle> recycleList = new ArrayList<>();
            recycleList = recycleService.selectAnswerByQID(questionnaireID);
            if(recycleList.isEmpty()) {
                response = Response.createByErrorMessage("目前还没有人答题~");
                return  response;
            }
            number = recycleService.peopleNumber(questionnaireID);
            System.out.println("人数:"+number);
            map.put("number", number);

            RecycleQuestion recycleQuestion = new RecycleQuestion();
            ArrayList<RecycleQuestionDetail> detailList = new ArrayList<>();
            ArrayList<Integer> data = new ArrayList<>();
            RecycleQuestionDetail recycleQuestionDetail;
            int currentPosition = -1;
            int answerNumber = 0;
            int questionPosition = 0;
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
                    questionPosition+=1;
                    recycleQuestion.setId(questionPosition);
                    recycleQuestion.setTopic(question.getLabel());
                    recycleQuestion.setType(questionTypeUtil.transType.get(question.getQuestionType()));
                    boolean type = (question.getQuestionType().equals("RADIO"))
                            ||(question.getQuestionType().equals("CHECKBOX"))||(question.getQuestionType().equals("SELECT"));
                    if(type) {      //初始化Data
                        System.out.println(question.getExpand());
                        ArrayList<Map<String, Object>> temXData = ExpandUtil.getOptions(question.getExpand());
                        ArrayList<String> xData = new ArrayList<>();
                        for(Map<String, Object> temMap : temXData) {
                            xData.add((String) temMap.get("label"));
                        }
                        recycleQuestion.setXData(xData);
                        for(int i=0;i<xData.size();i++) {
                            data.add(0);
                        }
                    }
                    currentPosition = tem.getQuestionPosition();
                }

                recycleQuestionDetail.setUserID(tem.getUserID());
                recycleQuestionDetail.setAnswerTime(df.format(tem.getAnswerTime()));
                recycleQuestionDetail.setText(tem.getText());
                detailList.add(recycleQuestionDetail);
                answerNumber += 1;
                if(recycleQuestion.getXData()!=null) {
                    String[] ss = tem.getText().split(",");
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

    @SneakyThrows
    @PostMapping("/api/fillQuestionnaire")                          //!!!!!!!!!!!!!!!!!!!!!!!!!
    public Response fillQuestionnaire(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
//        int questionnaireID = Integer.parseInt((String) reMap.get("questionnaireID"));
        String temtime = (String) reMap.get("completeTime");
        Date time = df.parse(temtime);
        int projectKey = (int) reMap.get("projectKey");
        String processData = (String) reMap.get("processData");
        try {
            String userID= null;
            Map<String, Object> answerMap = ExpandUtil.getAnswers(processData);
            Questionnaire questionnaire = questionnaireService.selectQuestionnaireByQuestionnaireID(projectKey);
            HttpSession session = request.getSession();
            if(questionnaire.isOnlyOnce()) {
                if(session.getAttribute("uid")!=null && session.getAttribute("uid").toString().length()!=0) {
                    userID = session.getAttribute("uid").toString();
                }
//                else {
//                    userID = "anonymous-"+ SecretKeyUtil.getSecretKey();
//                }
            } else {
                userID = "anonymous-"+ SecretKeyUtil.getSecretKey();
            }


            Map<String, Object> returnMap = new HashMap<>();
            returnMap.put("userID",userID);

            if(questionnaire.getQuestionnaireType()==1 || questionnaire.getQuestionnaireType()==2) {
                ArrayList<Recycle> record = recycleService.selectSinglePersonAnswer(projectKey, userID);
                if(record.size()!=0) {
                    System.out.println(record.size());
                    response = Response.createByErrorMessage("您已经填写过该问卷");          //mark
                    return  response;
                }
            }
            for (Object map : answerMap.entrySet()){                                 //所有题目的作答情况
                Recycle recycle = new Recycle();
                recycle.setAnswerTime(time);
                recycle.setQuestionnaireID(projectKey);
                recycle.setUserID(userID);
                String other = "";
                Map.Entry single =  (Map.Entry)map;
                String s = single.getKey().toString();
                if(s.charAt(s.length() - 1) == 'r') {
                    continue;
                }

                System.out.println(single.getKey()+"     " + single.getValue());
                if(single.getValue().equals("其他") &&            //若选择选了其他
                        !(s.charAt(s.length() - 1)=='r')) {
                    int length = single.getKey().toString().length();
                    for(Object tem : answerMap.entrySet()) {
                        Map.Entry singletem = (Map.Entry)tem;
                        String singletemfield = singletem.getKey().toString();
                        if((singletemfield.length()==length+5) && (singletemfield.indexOf(single.getKey().toString())==0)) {
                            other = (String) singletem.getValue();
                            break;
                        }
                    }
                }
                int questionPosition = Integer.parseInt(single.getKey().toString().substring(5,8));
                Question question = questionService.selectQuestionByProjectKeyAndFormItemId(projectKey,questionPosition);
                boolean type = (question.getQuestionType().equals("RADIO"))
                        ||(question.getQuestionType().equals("CHECKBOX"))||(question.getQuestionType().equals("SELECT"));
                if(type) {
                    ArrayList<Map<String, Object>> temXData = ExpandUtil.getOptions(question.getExpand()); //问题的选项
                    if(questionnaire.getQuestionnaireType()==2) {
                        if(!temXData.get(0).get("tot").toString().equals("0")) {
                            int index = 0;
                            int effective = 0;
//                        for(Map<String, Object> tem : temXData) {           //问题的各个选项
//                            System.out.println(tem.get("label"));
//                        }
                            for(Map<String, Object> tem : temXData) {
                                String[] ss = single.getValue().toString().split(",");
                                for(String answer : ss) {
                                    if(tem.get("label").toString().equals(answer)) {
                                        if((int)tem.get("rest")!=0) {
                                            System.out.println("mark"+tem.get("label")+"   "+tem.get("rest")+"     "+index);
                                            String newExpand = ExpandUtil.updateRest(temXData, index);
                                            questionService.updateExpand(question.getQuestionID(), newExpand);
                                            effective = 1;
                                        }

                                    }System.out.println("tem-label:"+tem.get("label").toString()+"answer:"+answer+"    "+index);
                                }

                                index += 1;
                            }
                            if(effective == 0) {
                                recycleService.deleteRecord(projectKey, userID);
                                response = Response.createByErrorMessage("抱歉，人数已满");
                                return response;
                            }
                        }
                    }
                }
                recycle.setQuestionPosition(questionPosition);
                recycle.setQuestionID(question.getQuestionID());
                recycle.setText(single.getValue().toString());
                recycle.setOther(other);
                if(questionnaire.getQuestionnaireType()==3 &&
                        recycleService.doRecord(projectKey, userID, question.getQuestionID())!=null) {
                    recycleService.updateTestRecord(single.getValue().toString(),projectKey,userID, question.getQuestionID());
                } else {
                    recycleService.createRecycle(recycle);
                }

            }                       //mark
            response = Response.createBySuccess("userID",returnMap);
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
        questionTypeUtil.setTransType(new HashMap<>());
        try {
            List<PersonalAnswer> questionList = new ArrayList<>();
            ArrayList<Recycle> record = recycleService.selectSinglePersonAnswer(questionnaireID,userID);
            Date time = new Date();
            int questionPosition = 0;
            for(Recycle tem : record) {
                time = tem.getAnswerTime();
                PersonalAnswer question = new PersonalAnswer();
                questionPosition+=1;
                question.setId(questionPosition);
                Question questionres = questionService.selectQuestionByQuestionID(tem.getQuestionID());
                question.setType(questionTypeUtil.transType.get(questionres.getQuestionType()));
                question.setTopic(questionres.getLabel());
                question.setText(tem.getText());
                questionList.add(question);
            }
            map.put("qid",questionnaireID);
            map.put("id",userID);
            map.put("time",df.format(time));                                       //目前是最后一题作答时间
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
        Map<String, ArrayList<Object>> map = new HashMap<>();
        Map<String, Object> returnMap = new HashMap<>();
        Map<String, String> jsonField = new HashMap<>();
        ArrayList<Object> returnList = new ArrayList<>();
        ArrayList<Object> header = new ArrayList<>();
        int questionnaireID = Integer.parseInt((String) reMap.get("questionnaireID"));
        try {
            header.add("id");
            header.add("time");
            List<Recycle> recycleList = recycleService.selectAnswerByQID(questionnaireID);
            int lastPosition = -1;          //jsonField
            Question question = new Question();                 //mark
            for(Recycle tem : recycleList) {
                if(tem.getQuestionPosition()!=lastPosition) {
                    question = questionService.selectQuestionByQuestionID(tem.getQuestionID());     //mark
                    header.add(question.getLabel());
                    lastPosition = tem.getQuestionPosition();
                }
            }
            returnList.add(header);
            ArrayList<Object> personalAnswerList = new ArrayList<>();
            ArrayList<Recycle> recycles = recycleService.selectAnswerExcel(questionnaireID);
            int id = 0;
            String userID = "";
            for(Recycle tem : recycles) {
                if(!userID.equals(tem.getUserID())) {
                    if(id!=0) {
                        returnList.add(personalAnswerList);
                        personalAnswerList = new ArrayList<>();
                    }
                    id+=1;
                    personalAnswerList.add(id);
                    personalAnswerList.add(df.format(tem.getAnswerTime()));
                    userID = tem.getUserID();
                }
                personalAnswerList.add(tem.getText());
            }
            if(!recycles.isEmpty())
            returnList.add(personalAnswerList);
            map.put("excelList",returnList);
            response = Response.createBySuccess("excelList", map);
        }catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/questionnaire/answerlist")           //mark userName
    public Response answerList(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response =null;
        Map<String, Object> map = new HashMap<>();
        int questionnaireID = Integer.parseInt((String) reMap.get("questionnaireID"));
        ArrayList<Map<String, Object>> informationList = new ArrayList<>();
        Map<String, Object> singleInformation = new HashMap<>();
        try{
            int id = 0;
            String userID = "";
            Date time = new Date();
            ArrayList<Recycle> recycleList = recycleService.selectAnswerExcel(questionnaireID);

            for(Recycle tem : recycleList) {
                if(!userID.equals(tem.getUserID())) {
                    if(id!=0) {
                        informationList.add(singleInformation);
                        singleInformation = new HashMap<>();
                    }
                    userID = tem.getUserID();
                    id+=1;
                    singleInformation.put("id",id);
                    singleInformation.put("userID",userID);
                    ArrayList<Recycle> recycles = recycleService.selectSinglePersonAnswer(questionnaireID, userID);
                    ArrayList<PersonalAnswer> detailList = new ArrayList<>();
                    for(Recycle recycle : recycles) {
                        PersonalAnswer personalAnswer = new PersonalAnswer();
                        Question question = questionService.selectQuestionByQuestionID(recycle.getQuestionID());
                        personalAnswer.setText(recycle.getText());
                        personalAnswer.setTopic(question.getLabel());
                        personalAnswer.setType(question.getQuestionType());
                        personalAnswer.setId(recycle.getQuestionID());
                        detailList.add(personalAnswer);
                    }
                    if(userID.length()>10 && userID.charAt(9)=='-'){
                        singleInformation.put("name","anonymous");
                    }else {
                        singleInformation.put("name",userService.selectUserByUserID(tem.getUserID()).getUserName());
                    }
                    singleInformation.put("time",df.format(tem.getAnswerTime()));
                    singleInformation.put("detailList",detailList);
                }
                time = tem.getAnswerTime();
            }
            if(!recycleList.isEmpty()) {
                singleInformation.put("time",df.format(time));
                informationList.add(singleInformation);
            }

            map.put("answerList",informationList);
            response = Response.createBySuccess("answerList",map);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    @PostMapping("/api/answer_record")
    public Response haveYouDoThisBeFore(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        Map<String, Object> map = new HashMap<>();
        int questionnaireID = (int) reMap.get("questionnaireID");
        String userID = (String) reMap.get("userID");
        try {
            ArrayList<Recycle> recycle = recycleService.selectSinglePersonAnswer(questionnaireID, userID);
            if(recycle.size()!=0) {
                map.put("answerSituation",false);
            } else {
                map.put("answerSituation",true);
            }
            response = Response.createBySuccess("situation",map);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }

    //考试
    @PostMapping("/api/test_result")
    public Response testResultQuery(HttpServletRequest request, @RequestBody Map<String, Object> reMap) {
        Response response = null;
        int questionnaireID = Integer.parseInt((String) reMap.get("questionnaireID"));
        String userID = (String) reMap.get("userID");
        Map<String, Object> map = new HashMap<>();
        QuestionTypeUtil questionTypeUtil = new QuestionTypeUtil();
        questionTypeUtil.setTransType(new HashMap<>());
        try {
            int totalScore = 0;
            int score = 0;
            int correct = 0;
            ArrayList<Question> questions = questionService.selectQuestionByProjectKey(questionnaireID);
            for(Question tem : questions) {
                totalScore += tem.getScore();
            }
            map.put("totalScore", totalScore);
            List<PersonalTestAnswer> questionList = new ArrayList<>();
            ArrayList<Recycle> record = recycleService.selectSinglePersonAnswer(questionnaireID,userID);
            Date time = new Date();
            for(Recycle tem : record) {
                time = tem.getAnswerTime();
                PersonalTestAnswer question = new PersonalTestAnswer();
                Question temQuestion = questionService.selectQuestionByQuestionID(tem.getQuestionID());
                String questionType = questionTypeUtil.transType.get(temQuestion.getQuestionType());
                String topic = temQuestion.getLabel();
                String answer = temQuestion.getAnswer();
                int questionScore = temQuestion.getScore();
                boolean required = temQuestion.isRequired();
                question.setId(tem.getQuestionPosition());
                question.setType(questionType);
                question.setTopic(topic);
                question.setText(tem.getText());
                question.setAnswer(answer);
                question.setScore(questionScore);
                question.setRequired(required);
                if(JudgeUtil.judge(questionType, answer, tem.getText())) {
                    System.out.println(question.getId());
                    score += questionScore;
                    correct +=1;
                }
                questionList.add(question);
            }
            map.put("qid",questionnaireID);
            map.put("id",userID);
            map.put("time",df.format(time));                                       //目前是最后一题作答时间
            map.put("questions",questionList);
            map.put("score", score);
            map.put("correct", correct);
            response = Response.createBySuccess("personal",map);
        } catch (Exception e) {
            e.printStackTrace();
            response = Response.createByError();
        }
        return response;
    }
}
