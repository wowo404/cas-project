package org.liu.app1.model.dto;

import lombok.Data;

/**
 * @Author lzs
 * @Date 2022/5/20 13:48
 **/
@Data
public class SessionUserModel {
    private Long id;
    private String username, ticket;
}
