package top.linyuxb.lycloud.samples.server4.impl;

import com.alibaba.fastjson2.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import top.linyuxb.lycloud.rpc.starter.annotation.LyRpcVersion;
import top.linyuxb.lycloud.samples.config.service.IServerService;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/6/5 11:29
 * @Desc:
 */
@Slf4j
@Service(value = "serverService001")
@LyRpcVersion(version = "001")
public class ServerServiceImpl implements IServerService {
    @Override
    public JSONObject test(String info, Integer number, Boolean type) {
        log.info("server4 serverService001 test,info:{},number:{},type:{}", info, number, type);
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("class", "server4 serverService001");
        jsonObject.put("method", "server4 test");
        jsonObject.put("info", info);
        jsonObject.put("number", number);
        jsonObject.put("type", type);
        return jsonObject;
    }
}
