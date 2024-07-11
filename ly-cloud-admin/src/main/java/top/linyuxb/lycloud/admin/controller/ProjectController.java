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
import top.linyuxb.lycloud.admin.entity.XxlConfProjectEntity;
import top.linyuxb.lycloud.admin.repository.XxlConfNodeRepository;
import top.linyuxb.lycloud.admin.repository.XxlConfProjectRepository;

import java.util.ArrayList;
import java.util.List;

/**
 * 项目管理
 *
 * @author xuxueli 2016-10-02 20:52:56
 */
@Controller
@RequestMapping("/project")
public class ProjectController {

    @Resource
    private XxlConfProjectRepository xxlConfProjectRepository;
    @Resource
    private XxlConfNodeRepository xxlConfNodeRepository;

    @RequestMapping
    @PermessionLimit(adminuser = true)
    public String index(Model model) {

        List<XxlConfProjectEntity> list = xxlConfProjectRepository.findAll();
        model.addAttribute("list", list);

        return "project/project.index";
    }

    @RequestMapping("/save")
    @PermessionLimit(adminuser = true)
    @ResponseBody
    public ReturnT<String> save(XxlConfProjectEntity xxlConfProject) {

        // valid
        if (StringUtils.isBlank(xxlConfProject.getAppname())) {
            return new ReturnT<String>(500, "AppName不可为空");
        }
        if (xxlConfProject.getAppname().length() < 4 || xxlConfProject.getAppname().length() > 100) {
            return new ReturnT<String>(500, "Appname长度限制为4~100");
        }
        if (StringUtils.isBlank(xxlConfProject.getTitle())) {
            return new ReturnT<String>(500, "请输入项目名称");
        }

        // valid repeat
        XxlConfProjectEntity existProject = xxlConfProjectRepository.findByAppname(xxlConfProject.getAppname());
        if (existProject != null) {
            return new ReturnT<String>(500, "Appname已存在，请勿重复添加");
        }

        xxlConfProjectRepository.save(xxlConfProject);
        return ReturnT.SUCCESS;
    }

    @RequestMapping("/update")
    @PermessionLimit(adminuser = true)
    @ResponseBody
    public ReturnT<String> update(XxlConfProjectEntity xxlConfProject) {

        // valid
        if (StringUtils.isBlank(xxlConfProject.getAppname())) {
            return new ReturnT<String>(500, "AppName不可为空");
        }
        if (StringUtils.isBlank(xxlConfProject.getTitle())) {
            return new ReturnT<String>(500, "请输入项目名称");
        }

        xxlConfProjectRepository.save(xxlConfProject);
        return ReturnT.SUCCESS;
    }

    @RequestMapping("/remove")
    @PermessionLimit(adminuser = true)
    @ResponseBody
    public ReturnT<String> remove(String appname) {

        if (StringUtils.isBlank(appname)) {
            return new ReturnT<String>(500, "参数AppName非法");
        }

        // valid
        int list_count = (int) xxlConfNodeRepository.count(
                (root, criteriaQuery, cb) -> {
                    List<Predicate> predicates = new ArrayList<>();
                    if (StringUtils.isNotBlank(appname)) {
                        predicates.add(cb.equal(root.get("appname").as(String.class), appname));
                    }
                    return cb.and(predicates.toArray(new Predicate[predicates.size()]));
                }
        );
        if (list_count > 0) {
            return new ReturnT<String>(500, "拒绝删除，该项目下存在配置数据");
        }

        List<XxlConfProjectEntity> allList = xxlConfProjectRepository.findAll();
        if (allList.size() == 1) {
            return new ReturnT<String>(500, "拒绝删除, 需要至少预留一个项目");
        }

        int ret = xxlConfProjectRepository.deleteByAppname(appname);
        return (ret > 0) ? ReturnT.SUCCESS : ReturnT.FAIL;
    }

}
