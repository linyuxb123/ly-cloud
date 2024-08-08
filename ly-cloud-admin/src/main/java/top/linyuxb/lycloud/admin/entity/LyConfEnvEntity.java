package top.linyuxb.lycloud.admin.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/29 14:38
 * @Desc: 环境表 实体
 */
@Setter
@Getter
@Entity
@Table(name = "ly_conf_env")
public class LyConfEnvEntity extends BaseEntity{
    private String env;
    private String title;
    @Column(name = "`order`")
    private Integer order;
}
