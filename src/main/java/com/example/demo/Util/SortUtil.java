package com.example.demo.Util;

import com.example.demo.Entity.Question;
import com.example.demo.Service.QuestionService;
import com.sun.org.apache.xerces.internal.util.SynchronizedSymbolTable;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RequiredArgsConstructor
@Component
@RestController
public class SortUtil {
    /**
     * 排序默认自增因子
     */
    private final int SORT_DEFAULT_INCR_FACT = 65536;

    public int getInitialSortPosition() {
        return 65536;
    }
    @Autowired
    QuestionService questionService;

    /**
     * * 两个前提:位置的信息记录在任务的模型上(pos字段);一般两个任务的pos值相差很大(默认是65536);现在假设有任务 A, B, C.
     * * 列举几个常见的场景:如果C要移到A的前面, 那么后端会把 C.pos 改为 A.pos/2;若果C要移到A和B之间,
     * * 那么后端会把 C.pos 改为 (A.pos + B.pos)/2;如果B要移到C的后面, 那么后端会把 B.pos 改为 C.pos + 65536;
     * * 当然这里会有个极端情况需要处理(假设pos是整数):如果 A.pos 是 1, B.pos 是 2, C想移到A和B之间, 其实是没有一个整数可以用的,
     * * 针对这种情况, 后端会重新给整个列表的任务重新刷一遍pos值.
     * 排序之后重新计算
     *
     * @param beforePosition
     * @param afterPosition
     */
    public int calcSortPosition(int beforePosition, int afterPosition) {
        //最终位置
        int finalPos = 0;
        //第一个
        if (beforePosition == 0 ) {
            finalPos = afterPosition / 2;
        }
        boolean isCenter = (beforePosition !=0)  && (afterPosition!=0);
        if (isCenter) {
            finalPos = (beforePosition + afterPosition) / 2;
        }
        //最后一个
        if (afterPosition==0) {
            finalPos = beforePosition + SORT_DEFAULT_INCR_FACT;
        }
        return finalPos;
    }

}
