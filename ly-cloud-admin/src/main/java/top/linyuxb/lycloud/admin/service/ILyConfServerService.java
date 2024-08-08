package top.linyuxb.lycloud.admin.service;

import org.springframework.scheduling.annotation.Async;
import top.linyuxb.lycloud.admin.entity.LyConfServerEntity;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/8/8 16:16
 * @Desc: 配置中心，注册服务 服务器
 */
public interface ILyConfServerService {
    /**
     * 刷新服务配置
     *
     * @param lyConfServer
     */
    @Async
    void refreshServer(LyConfServerEntity lyConfServer);
}
