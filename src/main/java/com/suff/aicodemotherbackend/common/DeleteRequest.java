package com.suff.aicodemotherbackend.common;

import lombok.Data;

import java.io.Serializable;

/**
 * 专门用来接收前端删除请求的参数类
 */
@Data
public class DeleteRequest implements Serializable {

    /**
     * id
     */
    private Long id;

    private static final long serialVersionUID = 1L;
}
