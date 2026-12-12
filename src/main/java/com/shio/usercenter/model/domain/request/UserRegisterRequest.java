package com.shio.usercenter.model.domain.request;

import lombok.Data;

import java.io.Serializable;

/**
 * 用户注册请求体
 *
 * @author shio
 */
@Data
public class UserRegisterRequest implements Serializable {
    // 防止序列化冲突
    private static final long serialVersionUID = 1L;

    private String userAccount;
    private String userPassword;
    private String checkPassword;
}
