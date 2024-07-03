package top.linyuxb.lycloud.rpc.starter.common;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import top.linyuxb.lycloud.rpc.starter.dto.LyRpcServerDto;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Stream;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/6/6 15:36
 * @Desc: rpc负载均衡器
 * https://www.jb51.net/article/225909.htm#_lab2_0_0
 */
@Slf4j
public class LyRpcRibbonUtil {
    /**
     * 存放服务信息
     */
    private static final List<LyRpcServerDto> servers = new ArrayList<>();
    /**
     * 存放加权服务地址
     */
    private static final List<String> ipArrayList = new ArrayList<>();
    /**
     * 服务信息存放
     */
    private static String SERVER_INFO = "";
    /**
     * 轮询指针
     */
    private static int number = 0;
    /**
     * 加权轮询指针
     */
    private static int weightNumber = 0;

    /**
     * 初始化服务 返回服务数
     *
     * @param serverInfo
     * @return
     */
    public static Integer initServer(String serverInfo) {
        if (StrUtil.isEmpty(SERVER_INFO)) {
            SERVER_INFO = serverInfo;
        }
        if (CollUtil.isEmpty(servers)) {
            Lock lock = new ReentrantLock();
            try {
                if (lock.tryLock(5000, TimeUnit.MILLISECONDS)) {
                    try {
                        if (CollUtil.isEmpty(servers)) {
                            Stream.of(serverInfo.split(";"))
                                    .map(info -> {
                                        if (info.contains(",")) {
                                            String[] split = info.split(",");
                                            return LyRpcServerDto.builder()
                                                    .server(split[0])
                                                    .weight(Integer.valueOf(split[1]))
                                                    .build();
                                        }
                                        return LyRpcServerDto.builder()
                                                .server(info)
                                                .weight(10)
                                                .build();
                                    })
                                    .forEach(servers::add);
                        }
                        if (CollUtil.isEmpty(ipArrayList)) {
                            for (LyRpcServerDto server : servers) {
                                for (int i = 0; i < server.getWeight(); i++) {
                                    ipArrayList.add(server.getServer());
                                }
                            }
                        }
                    } finally {
                        lock.unlock();
                    }
                }
            } catch (InterruptedException e) {
                log.error("RoundRobin InterruptedException", e);
            }
        }
        return servers.size();
    }

    /**
     * 检查服务
     */
    private static void checkServer() {
        if (CollUtil.isEmpty(servers)) {
            for (int i = 0; i < 5; i++) {
                Integer i1 = initServer(SERVER_INFO);
                if (i1 > 0) {
                    return;
                }
            }
        }
    }

    /**
     * 轮询
     *
     * @return
     */
    public static String roundRobin() {
        checkServer();
        String serverName = null;
        Lock lock = new ReentrantLock();
        try {
            if (lock.tryLock(1000, TimeUnit.MILLISECONDS)) {
                try {
                    if (number >= servers.size()) {
                        number = 0;
                    }
                    serverName = servers.get(number).getServer();
                    //轮询+1
                    number++;
                } finally {
                    lock.unlock();
                }
            }
        } catch (InterruptedException e) {
            log.error("RoundRobin InterruptedException", e);
        }
        if (StringUtils.isBlank(serverName)) {
            serverName = servers.get(0).getServer();
        }
        return serverName;
    }

    /**
     * 加权轮询
     *
     * @return
     */
    public static String weightRobin() {
        checkServer();
        String serverName = null;
        Lock lock = new ReentrantLock();
        try {
            if (lock.tryLock(1000, TimeUnit.MILLISECONDS)) {
                try {
                    if (weightNumber >= ipArrayList.size()) {
                        weightNumber = 0;
                    }
                    serverName = ipArrayList.get(weightNumber);
                    //轮询+1
                    weightNumber++;
                } finally {
                    lock.unlock();
                }
            }
        } catch (InterruptedException e) {
            log.error("RoundRobin InterruptedException", e);
        }
        if (StringUtils.isBlank(serverName)) {
            serverName = ipArrayList.get(0);
        }
        return serverName;
    }

    /**
     * 随机
     *
     * @return
     */
    public static String random() {
        checkServer();
        return servers.get(RandomUtil.randomInt(servers.size())).getServer();
    }

    /**
     * 加权随机
     *
     * @return
     */
    public static String weightRandom() {
        checkServer();
        return ipArrayList.get(RandomUtil.randomInt(ipArrayList.size()));
    }

    /**
     * ip 哈希
     *
     * @param clientIP
     * @return
     */
    public static String ipHash(String clientIP) {
        checkServer();
        int hashCode = clientIP.hashCode();
        int pos = hashCode % servers.size();
        return servers.get(pos).getServer();
    }
}
