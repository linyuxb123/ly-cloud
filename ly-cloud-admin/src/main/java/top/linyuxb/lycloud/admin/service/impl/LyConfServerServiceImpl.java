package top.linyuxb.lycloud.admin.service.impl;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import top.linyuxb.lycloud.admin.constant.StatusEnum;
import top.linyuxb.lycloud.admin.entity.LyConfServerEntity;
import top.linyuxb.lycloud.admin.repository.LyConfServerRepository;
import top.linyuxb.lycloud.admin.service.ILyConfServerService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/8/8 16:17
 * @Desc:
 */
@Slf4j
@Service(value = "lyConfServerService")
public class LyConfServerServiceImpl implements ILyConfServerService {
    @Resource
    private LyConfServerRepository lyConfServerRepository;
    @Override
    public void refreshServer(LyConfServerEntity lyConfServer) {
        JSONObject json = new JSONObject();
        json.put("app",lyConfServer.getApp());
        json.put("env",lyConfServer.getEnv());
        String param = JSON.toJSONString(json);
        List<LyConfServerEntity> byStatusOrderByIdDesc = lyConfServerRepository.findByStatusOrderByIdDesc(StatusEnum.VALID.getType());
        for (LyConfServerEntity lyConfServer1 : byStatusOrderByIdDesc) {
            try {
                String url = "http://" + lyConfServer1.getServerIp() + ":" + lyConfServer1.getServerPort() + "/lyRpcClient/refreshServer";
                Map<String, String> headers = new HashMap<>();
                headers.put("user", lyConfServer1.getUser());
                headers.put("password", lyConfServer1.getUserPassword());
                HttpRequest.post(url)
                        .addHeaders(headers)
                        .body(param)
                        .timeout(1000)
                        .executeAsync();
            } catch (Exception e) {
                log.error("lyConfNodeService refreshConf error", e);
            }
        }
    }
}
