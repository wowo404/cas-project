package org.liu.casserver.controller;

import cn.hutool.core.util.StrUtil;
import lombok.RequiredArgsConstructor;
import org.justing.commons.util.JacksonUtil;
import org.liu.casserver.model.req.LoginReq;
import org.liu.casserver.model.resp.LoginResp;
import org.liu.casserver.service.LoginService;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;

import static org.liu.casserver.constants.Constants.COOKIE_NAME_CASTGC;
import static org.liu.casserver.constants.Constants.PARAMETER_NAME_TICKET;

/**
 * @Author lzs
 * @Date 2022/5/20 9:55
 **/
@RequiredArgsConstructor
@Controller
public class LoginController {

    private final LoginService loginService;

    @GetMapping({"/", "cas/login"})
    public String login(String service, HttpServletRequest request, HttpServletResponse response) throws UnsupportedEncodingException {
        String ticket = getTicket(request);
        if (null != ticket) {
            Boolean isExists = loginService.checkTicket(ticket);
            if (isExists) {
                if (StrUtil.isNotBlank(service)) {
                    //跳转回第三方服务
                    return "redirect:" + service + "?" + PARAMETER_NAME_TICKET + "=" + ticket;
                } else {
                    //跳转到认证服务器的欢迎页
                    return "welcome";
                }
            } else {
                //清除cookie，因为缓存中没有了
                Cookie cookie = new Cookie("CASTGC", null);
                cookie.setMaxAge(0);
                cookie.setPath(getCookiePath(request));
                cookie.setSecure(request.isSecure());
                response.addCookie(cookie);
                return "login";
            }
        }
        return "login";
    }

    private String getTicket(HttpServletRequest request) throws UnsupportedEncodingException {
        Cookie[] cookies = request.getCookies();
        for (Cookie cookie : cookies) {
            if (null != cookie && cookie.getName().equals(COOKIE_NAME_CASTGC)) {
                return JacksonUtil.stringToObject(URLDecoder.decode(cookie.getValue(), "UTF-8"), LoginResp.class).getTicket();
            }
        }
        return null;
    }

    private String getCookiePath(HttpServletRequest request) {
        String contextPath = request.getContextPath();
        return (contextPath.length() > 0) ? contextPath : "/";
    }

    @PostMapping("cas/login")
    public String login(@Validated LoginReq req, HttpServletRequest request, HttpServletResponse response) throws UnsupportedEncodingException {
        LoginResp loginResp = loginService.login(req);
        if (null == loginResp) {
            request.setAttribute("service", req.getService());
            request.setAttribute("error", true);
            return "login";
        }

        Cookie cookie = new Cookie("CASTGC", URLEncoder.encode(JacksonUtil.objectToString(loginResp), "UTF-8"));
        cookie.setPath(getCookiePath(request));
        cookie.setSecure(request.isSecure());
        response.addCookie(cookie);

        return "redirect:" + req.getService() + "?ticket=" + loginResp.getTicket();
    }

    @GetMapping("cas/logout")
    public String logout(HttpServletRequest request) throws UnsupportedEncodingException {
        String ticket = getTicket(request);
        loginService.logout(ticket);
        request.getSession().invalidate();
        request.setAttribute("logout", true);
        return "login";
    }

    @ResponseBody
    @GetMapping("cas/validate")
    public LoginResp validate(@RequestParam String ticket, @RequestParam String service) {
        return loginService.validate(ticket, service);
    }

}
