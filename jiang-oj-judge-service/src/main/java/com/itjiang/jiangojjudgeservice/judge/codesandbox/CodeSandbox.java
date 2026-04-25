package com.itjiang.jiangojjudgeservice.judge.codesandbox;


import com.itjiang.model.codesandbox.ExecuteCodeRequest;
import com.itjiang.model.codesandbox.ExecuteCodeResponse;

/**
 * 代码沙箱接口定义
 */
public interface CodeSandbox {

    /**
     * 执行代码
     *
     * @param executeCodeRequest
     * @return
     */
    ExecuteCodeResponse executeCode(ExecuteCodeRequest executeCodeRequest);
}
