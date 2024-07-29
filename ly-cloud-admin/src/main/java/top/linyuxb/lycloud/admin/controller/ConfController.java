package top.linyuxb.lycloud.admin.controller;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.collections4.CollectionUtils;
import top.linyuxb.lycloud.admin.entity.*;
import top.linyuxb.lycloud.admin.repository.LyConfProjectRepository;
import top.linyuxb.lycloud.admin.service.impl.LyConfNodeServiceImpl;
import top.linyuxb.lycloud.admin.utils.ReturnT;
import top.linyuxb.lycloud.admin.service.impl.LoginService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.Map;

import static top.linyuxb.lycloud.admin.web.interceptor.EnvInterceptor.CURRENT_ENV;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/29 14:43
 * @Desc: 配置管理
 */
@Controller
@RequestMapping("/conf")
public class ConfController {

    @Resource
    private LyConfProjectRepository lyConfProjectRepository;
    @Resource
    private LyConfNodeServiceImpl lyConfNodeService;

    @RequestMapping("")
    public String index(HttpServletRequest request, Model model, String app) {
        List<LyConfProjectEntity> list = lyConfProjectRepository.findAll();
        if (CollectionUtils.isEmpty(list)) {
            throw new RuntimeException("系统异常，无可用项目");
        }

        LyConfProjectEntity project = list.get(0);
        for (LyConfProjectEntity item : list) {
            if (item.getApp().equals(app)) {
                project = item;
            }
        }

        boolean ifHasProjectPermission =
                lyConfNodeService.ifHasProjectPermission(
                        (LyCloudUserEntity) request.getAttribute(LoginService.LOGIN_IDENTITY),
                        (String) request.getAttribute(CURRENT_ENV),
                        project.getApp()
                );

        model.addAttribute("ProjectList", list);
        model.addAttribute("project", project);
        model.addAttribute("ifHasProjectPermission", ifHasProjectPermission);

        return "conf/conf.index";
    }

    @RequestMapping("/pageList")
    @ResponseBody
    public Map<String, Object> pageList(HttpServletRequest request,
                                        @RequestParam(required = false, defaultValue = "0") int start,
                                        @RequestParam(required = false, defaultValue = "10") int length,
                                        String app,
                                        String key) {
        LyCloudUserEntity lyCloudUser = (LyCloudUserEntity) request.getAttribute(LoginService.LOGIN_IDENTITY);
        String loginEnv = (String) request.getAttribute(CURRENT_ENV);

        return lyConfNodeService.pageList(start, length, app, key, lyCloudUser, loginEnv);
    }

    /**
     * get
     *
     * @return
     */
    @RequestMapping("/delete")
    @ResponseBody
    public ReturnT<String> delete(HttpServletRequest request, String key) {
        LyCloudUserEntity lyCloudUser = (LyCloudUserEntity) request.getAttribute(LoginService.LOGIN_IDENTITY);
        String loginEnv = (String) request.getAttribute(CURRENT_ENV);

        return lyConfNodeService.delete(key, lyCloudUser, loginEnv);
    }

    /**
     * create/update
     *
     * @return
     */
    @RequestMapping("/add")
    @ResponseBody
    public ReturnT<String> add(HttpServletRequest request, LyConfNodeEntity lyConfNode) {
        LyCloudUserEntity lyCloudUser = (LyCloudUserEntity) request.getAttribute(LoginService.LOGIN_IDENTITY);
        String loginEnv = (String) request.getAttribute(CURRENT_ENV);
        // fill env
        lyConfNode.setEnv(loginEnv);

        return lyConfNodeService.add(lyConfNode, lyCloudUser, loginEnv);
    }

    /**
     * create/update
     *
     * @return
     */
    @RequestMapping("/update")
    @ResponseBody
    public ReturnT<String> update(HttpServletRequest request, LyConfNodeEntity lyConfNode) {
        LyCloudUserEntity lyCloudUser = (LyCloudUserEntity) request.getAttribute(LoginService.LOGIN_IDENTITY);
        String loginEnv = (String) request.getAttribute(CURRENT_ENV);
        // fill env
        lyConfNode.setEnv(loginEnv);

        return lyConfNodeService.update(lyConfNode, lyCloudUser, loginEnv);
    }

}
