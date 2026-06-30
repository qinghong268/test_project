package com.example.checkin.mapper;

import com.example.checkin.entity.Task;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface TaskMapper {
    List<Task> findAll();

    Task findById(Integer id);
}
