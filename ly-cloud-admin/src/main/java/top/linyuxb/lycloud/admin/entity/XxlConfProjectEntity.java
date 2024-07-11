package top.linyuxb.lycloud.admin.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/11 14:16
 * @Desc:
 */
@Setter
@Getter
@Entity
@Table(name = "xxl_conf_project")
public class XxlConfProjectEntity {
    @Id
    private Integer id;
    private String appname;     // 项目AppName
    private String title;       // 项目名称
}
