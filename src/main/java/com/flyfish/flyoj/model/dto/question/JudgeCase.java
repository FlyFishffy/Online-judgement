package com.flyfish.flyoj.model.dto.question;


import lombok.Data;

/**
 * 题目用例
 * @Auther: FlyFish
 * @CreateTime: 2025/7/2
 */
@Data
public class JudgeCase {

    /**
     * 输入用例
     */
    private String input;

    /**
     * 输出用例
     */
    private String output;
}
