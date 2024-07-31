package top.linyuxb.lycloud.config.samples.client.service;

import top.linyuxb.lycloud.config.samples.client.config.UserConfig;
import top.linyuxb.lycloud.config.samples.client.entity.UserBaseInfoEntity;
import top.linyuxb.lycloud.config.starter.annotation.LyConfigListener;

import java.util.List;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/6/14 11:33
 * @Desc:
 */
public interface IUserBaseInfoService {
    List<UserBaseInfoEntity> getUserInfos();
    Integer getKey01();
    String getKey02();
    UserConfig getUserConfig();

    void testListener1();

    @LyConfigListener(keys = "default.key01")
    void testListener2();

    void testListener3();
}
