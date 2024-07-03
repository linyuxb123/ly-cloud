package top.linyuxb.lycloud.rpc.starter.dto;

import lombok.*;
import top.linyuxb.lycloud.rpc.starter.constant.LyRpcRibbonType;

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
public class LyRpcRibbonDto {
    /**
     * 负载均衡器
     */
    private LyRpcRibbonType ribbonType;
    /**
     * 请求超时
     */
    private Integer timeOut;
    /**
     * 重试次数
     */
    private Integer retry;
}
