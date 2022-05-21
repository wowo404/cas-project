package org.liu.app1.model;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @Author lzs
 * @Date 2022/3/25 15:00
 **/
@Data
@TableName("role")
public class Role {
    @TableId
    private Long id;
    private String name;
}
