package top.linyuxb.lycloud.admin.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/29 14:43
 * @Desc: 微服务用户表 实体
 */
@Setter
@Getter
@Entity
@Table(name = "ly_cloud_user")
public class LyCloudUserEntity extends BaseEntity{
    private String username;
    private String password;
    private Integer permission;
    private String permissionData;
}
