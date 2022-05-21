package org.liu.app1.filter;

import cn.hutool.core.util.StrUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.liu.app1.model.resp.LoginResp;
import org.liu.app1.service.CasService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.GenericFilterBean;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

import static org.liu.app1.constants.Constants.PARAMETER_NAME_TICKET;
import static org.liu.app1.constants.Constants.SESSION_KEY_USER;

/**
 * @Author lzs
 * @Date 2022/5/20 13:43
 **/
@RequiredArgsConstructor
@Slf4j
@Component
public class SessionFilter extends GenericFilterBean {

    private final CasService casService;
    @Value("${cas.server.loginPage.url}")
    private String casServerLoginPageUrl;
    @Value("${my.server.url}")
    private String myServerUrl;

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        Object attribute = request.getSession().getAttribute(SESSION_KEY_USER);
        if (null == attribute) {
            //会话不存在，但链接上有ticket参数
            String ticket = request.getParameter(PARAMETER_NAME_TICKET);
            if (StrUtil.isNotBlank(ticket)) {
                //去cas服务器校验下ticket
                LoginResp loginResp = casService.validate(ticket);
                if (null != loginResp) {
                    request.getSession().setAttribute(SESSION_KEY_USER, loginResp);
                    chain.doFilter(request, response);
                } else {
                    //cas返回校验失败，跳转到cas认证页
                    toCasServerLoginPage(response);
                }
            } else {//会话不存在，ticket也没有，跳转到cas认证页
                toCasServerLoginPage(response);
            }
        } else {//本地会话还存在，不需要做什么
            chain.doFilter(request, response);
        }
    }

    private void toCasServerLoginPage(HttpServletResponse response) throws IOException {
        response.sendRedirect(casServerLoginPageUrl + "?service=" + myServerUrl);
    }
}
