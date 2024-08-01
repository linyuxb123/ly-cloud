package top.liinyuxb.lycloud.samples.client2.service;

import top.liinyuxb.lycloud.samples.client2.config.UserConfig;
import top.liinyuxb.lycloud.samples.client2.entity.UserBaseInfoEntity;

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

    void testListener2();

    void testListener3();
}
