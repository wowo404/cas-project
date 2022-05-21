package org.liu.casserver.model.req;

import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @Author lzs
 * @Date 2022/5/20 11:06
 **/
@Data
public class LoginReq {
    @NotBlank
    private String username, password, service;
}
