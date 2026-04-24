package com.itjiang.model.codesandbox;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * package com.itjiang.jiangoj.model.dto.question
 *
 * @author 江小康
 * date 2026/4/20 22:11
 * description 判题信息
 */
@Data
public class JudgeInfo {

    @Schema(description = "程序执行信息")
    private String message;

    @Schema(description = "消耗的内存")
    private Long memory;

    @Schema(description = "消耗的时间")
    private Long time;
}
