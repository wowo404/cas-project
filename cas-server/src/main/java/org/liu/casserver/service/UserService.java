package org.liu.casserver.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.liu.casserver.model.User;

/**
 * @Author lzs
 * @Date 2022/5/20 11:01
 **/
public interface UserService extends IService<User> {
    User getByUsername(String username);
}
