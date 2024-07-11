package top.linyuxb.lycloud.admin.controller;

import jakarta.annotation.Resource;
import jakarta.persistence.criteria.Predicate;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import top.linyuxb.lycloud.admin.controller.annotation.PermessionLimit;
import top.linyuxb.lycloud.admin.core.util.ReturnT;
import top.linyuxb.lycloud.admin.entity.XxlConfEnvEntity;
import top.linyuxb.lycloud.admin.entity.XxlConfNodeEntity;
import top.linyuxb.lycloud.admin.entity.XxlConfProjectEntity;
import top.linyuxb.lycloud.admin.entity.XxlConfUserEntity;
import top.linyuxb.lycloud.admin.repository.XxlConfEnvRepository;
import top.linyuxb.lycloud.admin.repository.XxlConfProjectRepository;
import top.linyuxb.lycloud.admin.repository.XxlConfUserRepository;
import top.linyuxb.lycloud.admin.service.impl.LoginService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author xuxueli 2018-03-01
 */
@Controller
@RequestMapping("/user")
public class UserController {

    @Resource
    private XxlConfUserRepository xxlConfUserRepository;
    @Resource
    private XxlConfProjectRepository xxlConfProjectRepository;
    @Resource
    private XxlConfEnvRepository xxlConfEnvRepository;

    @RequestMapping("")
    @PermessionLimit(adminuser = true)
    public String index(Model model) {

        List<XxlConfProjectEntity> projectList = xxlConfProjectRepository.findAll();
        model.addAttribute("projectList", projectList);

        List<XxlConfEnvEntity> envList = xxlConfEnvRepository.findAll();
        model.addAttribute("envList", envList);

        return "user/user.index";
    }

    @RequestMapping("/pageList")
    @PermessionLimit(adminuser = true)
    @ResponseBody
    public Map<String, Object> pageList(@RequestParam(required = false, defaultValue = "0") int start,
                                        @RequestParam(required = false, defaultValue = "10") int length,
                                        String username,
                                        int permission) {

        // xxlConfNode in mysql
        Specification<XxlConfUserEntity> querySpecifi = (root, criteriaQuery, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (StringUtils.isNotBlank(username)) {
                predicates.add(cb.equal(root.get("username").as(String.class), username));
            }
            if (permission > -1) {
                predicates.add(cb.equal(root.get("permission").as(Integer.class), permission));
            }
            return cb.and(predicates.toArray(new Predicate[predicates.size()]));
        };
        Page<XxlConfUserEntity> all = xxlConfUserRepository.findAll(querySpecifi,
                PageRequest.of((start > 0 ? start / length : 1), length));
        List<XxlConfUserEntity> data = all.getContent();
        int list_count = (int) all.getTotalElements();

        // package result
        Map<String, Object> maps = new HashMap<String, Object>();
        maps.put("data", data);
        maps.put("recordsTotal", list_count);        // 总记录数
        maps.put("recordsFiltered", list_count);    // 过滤后的总记录数
        return maps;
    }

    /**
     * add
     *
     * @return
     */
    @RequestMapping("/add")
    @PermessionLimit(adminuser = true)
    @ResponseBody
    public ReturnT<String> add(XxlConfUserEntity xxlConfUser) {

        // valid
        if (StringUtils.isBlank(xxlConfUser.getUsername())) {
            return new ReturnT<String>(ReturnT.FAIL.getCode(), "用户名不可为空");
        }
        if (StringUtils.isBlank(xxlConfUser.getPassword())) {
            return new ReturnT<String>(ReturnT.FAIL.getCode(), "密码不可为空");
        }
        if (!(xxlConfUser.getPassword().length() >= 4 && xxlConfUser.getPassword().length() <= 100)) {
            return new ReturnT<String>(ReturnT.FAIL.getCode(), "密码长度限制为4~50");
        }

        // passowrd md5
        String md5Password = DigestUtils.md5DigestAsHex(xxlConfUser.getPassword().getBytes());
        xxlConfUser.setPassword(md5Password);

        xxlConfUserRepository.save(xxlConfUser);
        return ReturnT.SUCCESS;
    }

    /**
     * delete
     *
     * @return
     */
    @RequestMapping("/delete")
    @PermessionLimit(adminuser = true)
    @ResponseBody
    public ReturnT<String> delete(HttpServletRequest request, String username) {

        XxlConfUserEntity loginUser = (XxlConfUserEntity) request.getAttribute(LoginService.LOGIN_IDENTITY);
        if (loginUser.getUsername().equals(username)) {
            return new ReturnT<String>(ReturnT.FAIL.getCode(), "禁止操作当前登录账号");
        }

        xxlConfUserRepository.deleteByUsername(username);
        return ReturnT.SUCCESS;
    }

    /**
     * update
     *
     * @return
     */
    @RequestMapping("/update")
    @PermessionLimit(adminuser = true)
    @ResponseBody
    public ReturnT<String> update(HttpServletRequest request, XxlConfUserEntity xxlConfUser) {

        XxlConfUserEntity loginUser = (XxlConfUserEntity) request.getAttribute(LoginService.LOGIN_IDENTITY);
        if (loginUser.getUsername().equals(xxlConfUser.getUsername())) {
            return new ReturnT<String>(ReturnT.FAIL.getCode(), "禁止操作当前登录账号");
        }

        // valid
        if (StringUtils.isBlank(xxlConfUser.getUsername())) {
            return new ReturnT<String>(ReturnT.FAIL.getCode(), "用户名不可为空");
        }

        XxlConfUserEntity existUser = xxlConfUserRepository.findByUsername(xxlConfUser.getUsername());
        if (existUser == null) {
            return new ReturnT<String>(ReturnT.FAIL.getCode(), "用户名非法");
        }

        if (StringUtils.isNotBlank(xxlConfUser.getPassword())) {
            if (!(xxlConfUser.getPassword().length() >= 4 && xxlConfUser.getPassword().length() <= 50)) {
                return new ReturnT<String>(ReturnT.FAIL.getCode(), "密码长度限制为4~50");
            }
            // passowrd md5
            String md5Password = DigestUtils.md5DigestAsHex(xxlConfUser.getPassword().getBytes());
            existUser.setPassword(md5Password);
        }
        existUser.setPermission(xxlConfUser.getPermission());

        xxlConfUserRepository.save(existUser);
        return ReturnT.SUCCESS;
    }

    @RequestMapping("/updatePermissionData")
    @PermessionLimit(adminuser = true)
    @ResponseBody
    public ReturnT<String> updatePermissionData(HttpServletRequest request,
                                                String username,
                                                @RequestParam(required = false) String[] permissionData) {

        XxlConfUserEntity existUser = xxlConfUserRepository.findByUsername(username);
        if (existUser == null) {
            return new ReturnT<String>(ReturnT.FAIL.getCode(), "参数非法");
        }

        String permissionDataArrStr = permissionData != null ? StringUtils.join(permissionData, ",") : "";
        existUser.setPermissionData(permissionDataArrStr);
        xxlConfUserRepository.save(existUser);

        return ReturnT.SUCCESS;
    }

    @RequestMapping("/updatePwd")
    @ResponseBody
    public ReturnT<String> updatePwd(HttpServletRequest request, String password) {

        // new password(md5)
        if (StringUtils.isBlank(password)) {
            return new ReturnT<String>(ReturnT.FAIL.getCode(), "密码不可为空");
        }
        if (!(password.length() >= 4 && password.length() <= 100)) {
            return new ReturnT<String>(ReturnT.FAIL.getCode(), "密码长度限制为4~50");
        }
        String md5Password = DigestUtils.md5DigestAsHex(password.getBytes());

        // update pwd
        XxlConfUserEntity loginUser = (XxlConfUserEntity) request.getAttribute(LoginService.LOGIN_IDENTITY);

        XxlConfUserEntity existUser = xxlConfUserRepository.findByUsername(loginUser.getUsername());
        existUser.setPassword(md5Password);
        xxlConfUserRepository.save(existUser);

        return ReturnT.SUCCESS;
    }

}
