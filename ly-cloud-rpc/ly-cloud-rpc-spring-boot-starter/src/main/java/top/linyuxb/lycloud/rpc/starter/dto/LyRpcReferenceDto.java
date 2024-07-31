package top.linyuxb.lycloud.rpc.starter.dto;

import lombok.*;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/31 23:02
 * @Desc:
 */
@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class LyRpcReferenceDto {
    /**
     * 服务名称
     */
    private String app;
    /**
     * 服务环境
     */
    private String env;
    /**
     * 远程调用版本
     */
    private String version;
}
