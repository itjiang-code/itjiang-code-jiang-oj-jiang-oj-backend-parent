package com.itjiang.jiangojserviceclient.service;


import com.itjiang.model.entity.Question;
import com.itjiang.model.entity.QuestionSubmit;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

/**
* @author 29357
* @description 针对表【question(题目表)】的数据库操作Service
* @createDate 2026-04-20 21:36:33
*/
@FeignClient(name = "jiang-oj-question-service",path = "api/question/inner")
public interface QuestionFeignClient {

    @GetMapping("get/id")
    Question getQuestionById(@RequestParam("questionId") Long questionId);

    @GetMapping("/question_submit/id")
    QuestionSubmit getQuestionSubmitById(@RequestParam("questionSubmitId") Long questionSubmitId);

    @PostMapping("/question_submit/update")
    Boolean updateQuestionSubmitById(@RequestBody QuestionSubmit questionSubmit);

}
