package org.liu.casserver.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * @Author lzs
 * @Date 2022/5/20 10:39
 **/
@Configuration
@MapperScan("org.liu.**.mapper")
public class MybatisPlusConfig {
}
