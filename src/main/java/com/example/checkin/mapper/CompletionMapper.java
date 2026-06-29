package com.example.checkin.mapper;

import com.example.checkin.entity.Completion;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface CompletionMapper {
    List<Completion> findAll();

    Completion findExisting(Completion completion);

    void insert(Completion completion);
}
