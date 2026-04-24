/**
 * package com.itjiang.jiangoj.model.dto.file
 *
 * @author 江小康
 * date 2026/4/19 23:09
 * description
 */
package com.itjiang.model.dto.file;

import lombok.Data;

import java.io.Serializable;

/**
 * package com.itjiang.jiangoj.common
 *
 * @author 江小康
 * date 2026/4/19 23:09
 * description 文件上传请求
 */
@Data
public class UploadFileRequest implements Serializable {

    /**
     * 业务
     */
    private String biz;

    private static final long serialVersionUID = 1L;
}
