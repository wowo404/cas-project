package org.liu.app1.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * @Author lzs
 * @Date 2022/5/20 15:22
 **/
@Slf4j
@Controller
public class LoginController {

    @Value("${cas.server.logout.url}")
    private String casServerLogoutUrl;

    @PostMapping("login")
    public void login(){

    }

    @GetMapping("logout")
    public String logout(HttpServletRequest request, HttpServletResponse response){
        request.getSession().invalidate();
        return "redirect:" + casServerLogoutUrl;
    }

}
