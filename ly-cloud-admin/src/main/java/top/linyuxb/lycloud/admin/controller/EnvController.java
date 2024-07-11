package top.linyuxb.lycloud.admin.controller;

import jakarta.annotation.Resource;
import jakarta.persistence.criteria.Predicate;
import top.linyuxb.lycloud.admin.controller.annotation.PermessionLimit;
import top.linyuxb.lycloud.admin.core.util.ReturnT;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import top.linyuxb.lycloud.admin.entity.XxlConfEnvEntity;
import top.linyuxb.lycloud.admin.repository.XxlConfEnvRepository;
import top.linyuxb.lycloud.admin.repository.XxlConfNodeRepository;

import java.util.ArrayList;
import java.util.List;

/**
 * 环境管理
 *
 * @author xuxueli 2018-05-30
 */
@Controller
@RequestMapping("/env")
public class EnvController {

    @Resource
    private XxlConfEnvRepository xxlConfEnvRepository;
    @Resource
    private XxlConfNodeRepository xxlConfNodeRepository;


    @RequestMapping
    @PermessionLimit(adminuser = true)
    public String index(Model model) {

        List<XxlConfEnvEntity> list = xxlConfEnvRepository.findAll();
        model.addAttribute("list", list);

        return "env/env.index";
    }

    @RequestMapping("/save")
    @PermessionLimit(adminuser = true)
    @ResponseBody
    public ReturnT<String> save(XxlConfEnvEntity xxlConfEnv) {

        // valid
        if (StringUtils.isBlank(xxlConfEnv.getEnv())) {
            return new ReturnT<String>(500, "Env不可为空");
        }
        if (xxlConfEnv.getEnv().length() < 3 || xxlConfEnv.getEnv().length() > 50) {
            return new ReturnT<String>(500, "Env长度限制为4~50");
        }
        if (StringUtils.isBlank(xxlConfEnv.getTitle())) {
            return new ReturnT<String>(500, "请输入Env名称");
        }

        // valid repeat
        XxlConfEnvEntity existEnv = xxlConfEnvRepository.findByEnv(xxlConfEnv.getEnv());
        if (existEnv != null) {
            return new ReturnT<String>(500, "Env已存在，请勿重复添加");
        }

        xxlConfEnvRepository.save(xxlConfEnv);
        return ReturnT.SUCCESS;
    }

    @RequestMapping("/update")
    @PermessionLimit(adminuser = true)
    @ResponseBody
    public ReturnT<String> update(XxlConfEnvEntity xxlConfEnv) {

        // valid
        if (StringUtils.isBlank(xxlConfEnv.getEnv())) {
            return new ReturnT<String>(500, "Env不可为空");
        }
        if (StringUtils.isBlank(xxlConfEnv.getTitle())) {
            return new ReturnT<String>(500, "请输入Env名称");
        }

        xxlConfEnvRepository.save(xxlConfEnv);
        return ReturnT.SUCCESS;
    }

    @RequestMapping("/remove")
    @PermessionLimit(adminuser = true)
    @ResponseBody
    public ReturnT<String> remove(String env) {

        if (StringUtils.isBlank(env)) {
            return new ReturnT<String>(500, "参数Env非法");
        }

        // valid
        int list_count = (int) xxlConfNodeRepository.count(
                (root, criteriaQuery, cb) -> {
                    List<Predicate> predicates = new ArrayList<>();
                    if (StringUtils.isNotBlank(env)) {
                        predicates.add(cb.equal(root.get("env").as(String.class), env));
                    }
                    return cb.and(predicates.toArray(new Predicate[predicates.size()]));
                }
        );
        if (list_count > 0) {
            return new ReturnT<String>(500, "拒绝删除，该Env下存在配置数据");
        }

        // valid can not be empty
        List<XxlConfEnvEntity> allList = xxlConfEnvRepository.findAll();
        if (allList.size() == 1) {
            return new ReturnT<String>(500, "拒绝删除, 需要至少预留一个Env");
        }

        int ret = xxlConfEnvRepository.deleteByEnv(env);
        return (ret > 0) ? ReturnT.SUCCESS : ReturnT.FAIL;
    }

}
