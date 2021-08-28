package com.example.demo.Util;

public class JudgeUtil {
    public static boolean judge(String questionType, String answer, String text) {
        if (questionType.equals("RADIO")) {
            return text.equals(answer);
        }
        if (questionType.equals("CHECKBOX")) {
            String[] answerElement = answer.split(",");
            String[] textElement = text.split(",");
            int total = answerElement.length;
            if(total!=textElement.length) {
                return false;
            }
            int count = 0;
            for (String temAnswer : answerElement) {
                for (String temText : textElement) {
                    if (temText.equals(temAnswer))
                        count += 1;
                }
            }
            return count == total;
        }
        if(questionType.equals("INPUT")) {
            String[] answerElement = answer.split(",");
            String[] textElement = text.split(",");
            int total = answerElement.length;
            if(total!=textElement.length) {
                return false;
            }
            int count = 0;
            for (String temAnswer : answerElement) {
                for (String temText : textElement) {
                    if (temText.equals(temAnswer))
                        count += 1;
                    System.out.println(temAnswer+"  "+temText);
                }
            }
            return count == total;
        }
        return false;
    }
}
