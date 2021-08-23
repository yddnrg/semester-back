package com.example.demo.Dao;

import com.example.demo.Entity.Recycle;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;

@Mapper
public interface RecycleDao {
    public ArrayList<Recycle> selectAnswerByQID(int questionnaireID);
}
