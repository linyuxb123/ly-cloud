package top.linyuxb.lycloud.rpc.starter.properties;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/5/31 16:52
 * @Desc: ly-rpc 服务端端配置信息
 */
@Getter
@Setter
@ToString
@ConfigurationProperties(prefix = "ly-rpc-server")
public class LyRpcServerProperties {
    /**
     * 是否开启，默认关闭
     */
    private Boolean open = Boolean.FALSE;
    /**
     * 通讯类型：简单（点对点）
     */
    private String type = "simple";
    /**
     * 服务扫描地址，逗号分割
     */
    private String classes = "";
    /**
     * 认证用户
     */
    private String user = "";
    /**
     * 认证密码
     */
    private String password = "";
}
