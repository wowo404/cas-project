package org.liu.app1.service;

import org.liu.app1.model.resp.LoginResp;

/**
 * @Author lzs
 * @Date 2022/5/20 13:55
 **/
public interface CasService {
    LoginResp validate(String ticket);
}