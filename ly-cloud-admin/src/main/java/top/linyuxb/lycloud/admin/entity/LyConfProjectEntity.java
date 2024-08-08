package top.linyuxb.lycloud.admin.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/29 14:47
 * @Desc: 项目表 实体
 */
@Setter
@Getter
@Entity
@Table(name = "ly_conf_project")
public class LyConfProjectEntity extends BaseEntity{
    private String app;
    private String title;
}
