package com.itjiang.jiangojquestionservice.controller.inner;

import com.itjiang.jiangojquestionservice.service.QuestionService;
import com.itjiang.jiangojquestionservice.service.QuestionSubmitService;
import com.itjiang.jiangojserviceclient.service.QuestionFeignClient;
import com.itjiang.model.entity.Question;
import com.itjiang.model.entity.QuestionSubmit;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;



/**
 * package com.itjiang.jiangojuserservice.inner
 *
 * @author 江小康
 * date 2026/4/24 21:35
 * description 该服务式给内部调用的,不是给前端的
 */
@RestController
@RequestMapping("/inner")
public class QuestionInnerController implements QuestionFeignClient {

    @Resource
    private QuestionService questionService;
    @Resource
    private QuestionSubmitService questionSubmitService;

    @Override
    @GetMapping("get/id")
    public Question getQuestionById(@RequestParam("questionId") Long questionId){
        return questionService.getById(questionId);
    }

    @Override
    @GetMapping("/question_submit/id")
    public QuestionSubmit getQuestionSubmitById(@RequestParam("questionSubmitId") Long questionSubmitId){
        return questionSubmitService.getById(questionSubmitId);
    }

    @Override
    @PostMapping("/question_submit/update")
    public Boolean updateQuestionSubmitById(@RequestBody QuestionSubmit questionSubmit){
        return questionSubmitService.updateById(questionSubmit);
    }
}
