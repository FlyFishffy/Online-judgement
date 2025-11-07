package com.flyfish.flyoj.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.flyfish.flyoj.common.ErrorCode;
import com.flyfish.flyoj.exception.BusinessException;
import com.flyfish.flyoj.mapper.QuestionSubmitMapper;
import com.flyfish.flyoj.mapper.QuestionSubmitMapper;
import com.flyfish.flyoj.model.dto.questionsubmit.JudgeInfo;
import com.flyfish.flyoj.model.dto.questionsubmit.QuestionSubmitAddRequest;
import com.flyfish.flyoj.model.entity.*;
import com.flyfish.flyoj.service.QuestionService;
import com.flyfish.flyoj.service.QuestionSubmitService;
import com.flyfish.flyoj.service.QuestionService;
import com.flyfish.flyoj.service.QuestionSubmitService;
import org.springframework.aop.framework.AopContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * @Author: FlyFish
 * @CreateTime: 2025/8/9
 */
public class QuestionSubmitServiceImpl extends ServiceImpl<QuestionSubmitMapper, QuestionSubmit>
        implements QuestionSubmitService {

    @Resource
    private QuestionService questionService;


    /**
     * 题目提交
     *
     * @param questionSubmitAddRequest
     * @param loginUser
     * @return
     */
    @Override
    public long doQuestionSubmit(QuestionSubmitAddRequest questionSubmitAddRequest, User loginUser) {
        Long questionId = questionSubmitAddRequest.getQuestionId();
        // 判断实体是否存在，根据类别获取实体
        Question question = questionService.getById(questionId);
        if (question == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND_ERROR);
        }
        // 是否已提交题目
        long userId = loginUser.getId();
        QuestionSubmit questionSubmit = new QuestionSubmit();
        questionSubmit.setUserId(userId);
        questionSubmit.setQuestionId(questionId);
        questionSubmit.setCode(questionSubmit.getCode());
        questionSubmit.setLanguage(questionSubmit.getLanguage());
        // todo 设置初始状态
        questionSubmit.setStatus(0);
        questionSubmit.setJudgeInfo("{}");
        boolean result = save(questionSubmit);
        if(!result) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "数据提交失败");
        }
        return questionSubmit.getId();
    }
}
