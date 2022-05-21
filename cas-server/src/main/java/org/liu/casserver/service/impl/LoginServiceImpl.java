package org.liu.casserver.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.lang.UUID;
import cn.hutool.core.util.StrUtil;
import lombok.RequiredArgsConstructor;
import org.justing.commons.util.JacksonUtil;
import org.liu.casserver.model.User;
import org.liu.casserver.model.req.LoginReq;
import org.liu.casserver.model.resp.LoginResp;
import org.liu.casserver.service.LoginService;
import org.liu.casserver.service.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

import static org.liu.casserver.constants.Constants.KEY_TICKET;

/**
 * @Author lzs
 * @Date 2022/5/20 11:05
 **/
@RequiredArgsConstructor
@Service
public class LoginServiceImpl implements LoginService {

    private final UserService userService;
    private final StringRedisTemplate stringRedisTemplate;
    @Value("${server.servlet.session.timeout}")
    private Duration sessionTimeout;

    @Override
    public LoginResp login(LoginReq req) {
        User user = userService.getByUsername(req.getUsername());
        if (null != user) {
            if (req.getPassword().equals(user.getPassword())) {
                user.setPassword(null);
                LoginResp loginResp = BeanUtil.copyProperties(user, LoginResp.class);
                loginResp.setTicket(UUID.fastUUID().toString());
                //要保存ticket
                String json = JacksonUtil.objectToString(loginResp);
                stringRedisTemplate.boundValueOps(KEY_TICKET + loginResp.getTicket()).set(json, sessionTimeout);
                return loginResp;
            }
        }
        return null;
    }

    @Override
    public LoginResp validate(String ticket, String service) {
        String loginRespStr = stringRedisTemplate.boundValueOps(KEY_TICKET + ticket).get();
        if (StrUtil.isNotBlank(loginRespStr)) {
            return JacksonUtil.stringToObject(loginRespStr, LoginResp.class);
        }
        return null;
    }

    @Override
    public Boolean checkTicket(String ticket) {
        return stringRedisTemplate.hasKey(KEY_TICKET + ticket);
    }

    @Override
    public void logout(String ticket) {
        stringRedisTemplate.delete(KEY_TICKET + ticket);
    }
}
