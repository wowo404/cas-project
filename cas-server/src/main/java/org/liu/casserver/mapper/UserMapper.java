package org.liu.casserver.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.liu.casserver.model.User;

/**
 * @Author lzs
 * @Date 2022/5/20 10:59
 **/
@Mapper
public interface UserMapper extends BaseMapper<User> {
}
