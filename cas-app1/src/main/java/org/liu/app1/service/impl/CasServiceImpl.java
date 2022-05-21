package org.liu.app1.service.impl;

import lombok.RequiredArgsConstructor;
import org.liu.app1.model.resp.LoginResp;
import org.liu.app1.service.CasService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import static org.liu.app1.constants.Constants.PARAMETER_NAME_TICKET;

/**
 * @Author lzs
 * @Date 2022/5/20 13:55
 **/
@RequiredArgsConstructor
@Service
public class CasServiceImpl implements CasService {

    private final RestTemplate restTemplate;
    @Value("${cas.server.validate.url}")
    private String casServerUrl;
    @Value("${my.server.url}")
    private String myServerUrl;

    @Override
    public LoginResp validate(String ticket) {
        String url = casServerUrl + "?" + PARAMETER_NAME_TICKET + "=" + ticket + "&service=" + myServerUrl;
        return restTemplate.getForObject(url, LoginResp.class);
    }

}
