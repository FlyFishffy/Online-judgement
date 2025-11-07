package com.flyfish.flyoj.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.flyfish.flyoj.model.entity.QuestionSubmit;
import org.apache.ibatis.annotations.Mapper;


/**
* @author 22621
* @description 针对表【qustion_submit(题目提交表)】的数据库操作Mapper
* @createDate 2025-07-01 17:07:50
* @Entity generator.domain.QustionSubmit
*/
@Mapper
public interface QuestionSubmitMapper extends BaseMapper<QuestionSubmit> {
}




