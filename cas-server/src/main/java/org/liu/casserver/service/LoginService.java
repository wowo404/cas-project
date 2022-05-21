package org.liu.casserver.service;

import org.liu.casserver.model.req.LoginReq;
import org.liu.casserver.model.resp.LoginResp;

/**
 * @Author lzs
 * @Date 2022/5/20 11:05
 **/
public interface LoginService {
    LoginResp login(LoginReq req);

    LoginResp validate(String ticket, String service);

    Boolean checkTicket(String ticket);

    void logout(String ticket);
}