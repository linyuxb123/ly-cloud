package top.linyuxb.lycloud.rpc.starter.common;

import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import top.linyuxb.lycloud.rpc.starter.dto.LyRpcRibbonDto;

import java.util.Map;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/6/6 17:35
 * @Desc: rpc全局数据透传
 */
@Slf4j
public class LyRpcData {
    /**
     * 存放rpc远程调用版本信息
     */
    private static final Map<String, String> RPC_VERSION_MAP = MapUtil.newHashMap();
    /**
     * 存放rpc远程调用负载均衡信息
     */
    private static final Map<String, LyRpcRibbonDto> RPC_RIBBON_MAP = MapUtil.newHashMap();

    /**
     * 放入版本
     *
     * @param key
     * @param version
     */
    public static void putVersion(String key, String version) {
        log.debug("LyRpcData putVersion key:{},version:{}", key, version);
        RPC_VERSION_MAP.put(key, version);
    }

    /**
     * 获取版本
     *
     * @param key
     * @return
     */
    public static String getVersion(String key) {
        String version = RPC_VERSION_MAP.getOrDefault(key, StrUtil.EMPTY);
        log.debug("LyRpcData getVersion key:{},version:{}", key, version);
        return version;
    }

    /**
     * 放入负载均衡器
     *
     * @param key
     * @param rpcRibbonDto
     */
    public static void putRibbon(String key, LyRpcRibbonDto rpcRibbonDto) {
        log.debug("LyRpcData putRibbon key:{},rpcRibbonDto:{}", key, rpcRibbonDto);
        RPC_RIBBON_MAP.put(key, rpcRibbonDto);
    }

    /**
     * 获取负载均衡器
     *
     * @param key
     * @return
     */
    public static LyRpcRibbonDto getRibbon(String key) {
        LyRpcRibbonDto rpcRibbonDto = RPC_RIBBON_MAP.getOrDefault(key, null);
        log.debug("LyRpcData getRibbon key:{},rpcRibbonDto:{}", key, rpcRibbonDto);
        return rpcRibbonDto;
    }
}
