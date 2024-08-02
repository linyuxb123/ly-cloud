package top.linyuxb.lycloud.admin.controller;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import top.linyuxb.lycloud.admin.entity.LyConfServerEntity;
import top.linyuxb.lycloud.admin.repository.LyConfServerRepository;
import top.linyuxb.lycloud.admin.utils.ReturnT;
import top.linyuxb.lycloud.admin.web.annotation.PermissionLimit;

import java.util.List;
import java.util.Objects;

import static top.linyuxb.lycloud.admin.web.interceptor.EnvInterceptor.CURRENT_ENV;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/29 14:43
 * @Desc: 环境管理
 */
@Controller
@RequestMapping("/server")
public class ServerController {
    @Resource
    private LyConfServerRepository lyConfServerRepository;

    @RequestMapping
    @PermissionLimit(adminuser = true)
    public String index(HttpServletRequest request, Model model) {
        String env = (String) request.getAttribute(CURRENT_ENV);
        List<LyConfServerEntity> list = lyConfServerRepository.findByEnvOrderByIdDesc(env);
        model.addAttribute("list", list);
        return "server/server.index";
    }

    @RequestMapping("/update")
    @PermissionLimit(adminuser = true)
    @ResponseBody
    public ReturnT<String> update(LyConfServerEntity lyConfServer) {
        if (Objects.isNull(lyConfServer.getId())) {
            return new ReturnT<>(500, "服务id不可为空");
        }
        lyConfServerRepository.editServer(lyConfServer.getId(), lyConfServer.getStatus(), lyConfServer.getWeight());
        return ReturnT.SUCCESS;
    }

}
