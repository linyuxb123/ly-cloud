package top.linyuxb.lycloud.rpc.starter.common;

import lombok.Getter;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/31 11:27
 * @Desc: 监听改变类型
 */
@Getter
public enum CommunicationTypeEnum {
    /**
     * 简单类型：直连
     */
    SIMPLE("simple"),
    /**
     * 注册中心：配置
     */
    REGISTER("register");

    CommunicationTypeEnum(String type) {
        this.type = type;
    }

    private final String type;

}
