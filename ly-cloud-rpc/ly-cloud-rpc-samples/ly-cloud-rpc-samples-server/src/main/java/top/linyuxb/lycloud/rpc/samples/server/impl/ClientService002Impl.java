package top.linyuxb.lycloud.rpc.samples.server.impl;

import com.alibaba.fastjson2.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import top.linyuxb.lycloud.rpc.samples.config.service.IClientService;
import top.linyuxb.lycloud.rpc.starter.annotation.LyRpcVersion;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/6/5 11:28
 * @Desc:
 */
@Slf4j
@Service(value = "clientService002")
@LyRpcVersion(version = "002")
public class ClientService002Impl implements IClientService {
    @Override
    public JSONObject test(String info, JSONObject json) {
        log.info("clientService002 test,info:{},number:{}", info, json);
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("class", "clientService002");
        jsonObject.put("method", "test");
        jsonObject.put("info", info);
        jsonObject.put("number", json);
        return jsonObject;
    }

    @Override
    public String getInfo(String info, Integer number, Boolean type) {
        log.info("clientService002 getInfo,info:{},number:{},type:{}", info, number, type);
        return "clientService002 getInfo" + info + "," + number + "," + type;
    }
}
