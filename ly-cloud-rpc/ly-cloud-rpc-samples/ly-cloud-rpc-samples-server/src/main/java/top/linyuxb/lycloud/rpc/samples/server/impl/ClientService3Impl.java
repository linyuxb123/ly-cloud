package top.linyuxb.lycloud.rpc.samples.server.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import top.linyuxb.lycloud.rpc.samples.config.service.IClientService3;

import java.io.File;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/10/11 15:09
 * @Desc:
 */
@Slf4j
@Service
public class ClientService3Impl implements IClientService3 {
    @Override
    public String pushFile(File file, Integer number) {
        log.info(file.getName());
        return number.toString();
    }
}
