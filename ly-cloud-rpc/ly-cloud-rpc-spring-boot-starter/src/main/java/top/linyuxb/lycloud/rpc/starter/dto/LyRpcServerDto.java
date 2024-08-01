package top.linyuxb.lycloud.rpc.starter.dto;

import lombok.*;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/6/7 11:38
 * @Desc:
 */
@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class LyRpcServerDto {
    /**
     * 服务地址
     */
    private String server;
    /**
     * 权重
     */
    private Integer weight;
    /**
     * 服务名称
     */
    private String app;
    /**
     * 服务环境
     */
    private String env;
    /**
     * 注册中心，服务-认证用户
     */
    private String user;
    /**
     * 注册中心，服务-认证密码
     */
    private String userPassword;
}
