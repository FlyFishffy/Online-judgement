package com.flyfish.flyoj.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.flyfish.flyoj.model.dto.questionsubmit.QuestionSubmitAddRequest;
import com.flyfish.flyoj.model.entity.QuestionSubmit;
import com.flyfish.flyoj.model.entity.User;

/**
 * @Author: FlyFish
 * @CreateTime: 2025/8/9
*/
public interface QuestionSubmitService extends IService<QuestionSubmit> {
    /**
     * 题目提交
     *
     * @param questionSubmitAddRequest
     * @param loginUser
     * @return
     */
    long doQuestionSubmit(QuestionSubmitAddRequest questionSubmitAddRequest, User loginUser);
}
