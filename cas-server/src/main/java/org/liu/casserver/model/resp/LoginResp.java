package org.liu.casserver.model.resp;

import lombok.Data;
import org.liu.casserver.model.User;

/**
 * @Author lzs
 * @Date 2022/5/20 11:29
 **/
@Data
public class LoginResp extends User {
    private String ticket;
}
