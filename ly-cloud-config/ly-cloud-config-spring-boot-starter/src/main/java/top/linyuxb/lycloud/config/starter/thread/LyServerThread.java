package top.linyuxb.lycloud.config.starter.thread;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import top.linyuxb.lycloud.common.common.LyConfigServerService;
import top.linyuxb.lycloud.common.properties.LyConfigProperties;
import top.linyuxb.lycloud.config.starter.common.LyConfigService;

import java.util.concurrent.TimeUnit;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/6/14 14:56
 * @Desc: ly-config 服务注册线程
 */
@Slf4j
public class LyServerThread {
    @Getter
    private static final LyServerThread instance = new LyServerThread();
    private Thread serverThread;
    private volatile boolean toStop = false;

    private LyServerThread() {
    }

    public void start(LyConfigProperties lyRpcClientProperties, String port) {
        serverThread = new Thread(() -> {
            while (!toStop) {
                try {
                    LyConfigServerService.register(lyRpcClientProperties, port);
                } catch (Exception e) {
                    if (!toStop) {
                        log.error("LyConfigThread error", e);
                    }
                }
                try {
                    if (!toStop) {
                        TimeUnit.SECONDS.sleep(lyRpcClientProperties.getServerInterval());
                    }
                } catch (InterruptedException e) {
                    if (!toStop) {
                        log.warn("LyConfigThread interrupted, error", e);
                    }
                }
            }
            log.info("LyConfigThread destroy");
        });
        serverThread.setDaemon(true);
        serverThread.setName("ly-config LyConfigThread");
        serverThread.start();
    }

    public void toStop() {
        toStop = true;
        if (serverThread != null) {
            serverThread.interrupt();
            try {
                serverThread.join();
            } catch (InterruptedException e) {
                log.error(e.getMessage(), e);
            }
        }
    }
}
