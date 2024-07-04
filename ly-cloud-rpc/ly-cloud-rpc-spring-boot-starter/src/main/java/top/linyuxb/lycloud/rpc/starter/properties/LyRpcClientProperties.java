package top.linyuxb.lycloud.rpc.starter.properties;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/5/31 16:51
 * @Desc: ly-rpc 客户端配置信息
 */
@Getter
@Setter
@ToString
@ConfigurationProperties(prefix = "ly-rpc-client")
public class LyRpcClientProperties {
    /**
     * 是否开启，默认关闭
     */
    private Boolean open = Boolean.FALSE;
    /**
     * 通讯类型：简单（点对点）
     */
    private String type = "simple";
    /**
     * 客户端扫描地址，逗号分割
     */
    private String classes = "";
    /**
     * 服务端地址，逗号分割
     */
    private String servers;
    /**
     * 认证用户
     */
    private String user = "";
    /**
     * 认证密码
     */
    private String password = "";
}
