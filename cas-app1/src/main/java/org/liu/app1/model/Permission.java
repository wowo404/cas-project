package org.liu.app1.model;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import javax.persistence.Id;

/**
 * @Author lzs
 * @Date 2022/3/25 15:38
 **/
@Data
@TableName("permission")
public class Permission {
    @Id
    private Long id;
    private String name, tag;
}
