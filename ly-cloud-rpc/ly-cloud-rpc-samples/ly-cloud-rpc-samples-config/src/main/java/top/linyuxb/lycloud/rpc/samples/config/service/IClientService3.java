package top.linyuxb.lycloud.rpc.samples.config.service;

import top.linyuxb.lycloud.rpc.starter.annotation.LyRpcMethod;
import top.linyuxb.lycloud.rpc.starter.annotation.LyRpcServer;

import java.io.File;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/10/11 15:07
 * @Desc:
 */
@LyRpcServer
public interface IClientService3 {
    @LyRpcMethod
    String pushFile(File file, Integer number);
}
