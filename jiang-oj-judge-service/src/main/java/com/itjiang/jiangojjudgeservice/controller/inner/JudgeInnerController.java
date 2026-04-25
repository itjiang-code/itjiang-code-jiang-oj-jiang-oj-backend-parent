package com.itjiang.jiangojjudgeservice.controller.inner;


import com.itjiang.jiangojjudgeservice.judge.JudgeService;
import com.itjiang.jiangojserviceclient.service.JudgeFeignClient;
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
public class JudgeInnerController implements JudgeFeignClient {

    @Resource
    private JudgeService judgeService;

    /**
     * 判题服务
     * @param questionSubmitId
     * @return
     */
    @Override
    @PostMapping("/do")
    public QuestionSubmit doJudge(@RequestParam("questionSubmitId") long questionSubmitId){
        return judgeService.doJudge(questionSubmitId);
    }

}
