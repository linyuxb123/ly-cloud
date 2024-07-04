package top.linyuxb.lycloud.rpc.starter.constant;

import lombok.Getter;
import top.linyuxb.lycloud.rpc.starter.common.LyRpcRibbonUtil;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/6/7 11:31
 * @Desc: 负载均衡器类型
 */
@Getter
public enum LyRpcRibbonType {
    ROUND_ROBIN("轮询", "roundRobin") {
        @Override
        public String getServer(String clientIP) {
            return LyRpcRibbonUtil.roundRobin();
        }
    },
    WEIGHT_ROBIN("加权轮询", "weightRobin") {
        @Override
        public String getServer(String clientIP) {
            return LyRpcRibbonUtil.weightRobin();
        }
    },
    RANDOM("随机", "random") {
        @Override
        public String getServer(String clientIP) {
            return LyRpcRibbonUtil.random();
        }
    },
    WEIGHT_RANDOM("加权随机", "weightRandom") {
        @Override
        public String getServer(String clientIP) {
            return LyRpcRibbonUtil.weightRandom();
        }
    },
    IP_HASH("ip哈希", "ipHash") {
        @Override
        public String getServer(String clientIP) {
            return LyRpcRibbonUtil.ipHash(clientIP);
        }
    },

    ;
    /**
     * 类型
     */
    private final String desc;
    private final String type;

    LyRpcRibbonType(String desc, String type) {
        this.desc = desc;
        this.type = type;
    }

    /**
     * 获取服务
     *
     * @param clientIP
     * @return
     */
    public abstract String getServer(String clientIP);
}
