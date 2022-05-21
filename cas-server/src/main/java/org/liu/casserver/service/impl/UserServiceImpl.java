package org.liu.casserver.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.liu.casserver.mapper.UserMapper;
import org.liu.casserver.model.User;
import org.liu.casserver.service.UserService;
import org.springframework.stereotype.Service;

/**
 * @Author lzs
 * @Date 2022/5/20 11:03
 **/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    @Override
    public User getByUsername(String username) {
        return super.lambdaQuery().eq(User::getUsername, username).one();
    }
}
