package com.itszb.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseEntity {
    // 状态码
    private Integer code;
    // 提示信息
    private String msg;
    // 查询到的结果数据
    private Object data;

    public ResponseEntity(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public ResponseEntity(Integer code, Object data) {
        this.code = code;
        this.data = data;
    }
}