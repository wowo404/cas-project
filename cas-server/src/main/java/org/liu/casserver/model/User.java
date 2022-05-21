package org.liu.casserver.model;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * user
 *
 * @Author lzs
 * @Date 2022/3/25 14:30
 **/
@Data
@TableName("user")
public class User {
    @TableId
    private Long id;
    private String username, password, firstName, lastName, email;
    private Integer status;
    private Date expiredTime;
}
