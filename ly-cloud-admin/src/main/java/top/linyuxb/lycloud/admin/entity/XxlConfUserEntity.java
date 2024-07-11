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
@Table(name = "xxl_conf_user")
public class XxlConfUserEntity {
    @Id
    private Integer id;
    private String username;
    private String password;
    private int permission;             // 权限：0-普通用户、1-管理员
    private String permissionData;      // 权限配置数据, 格式 "appname#env,appname#env02"

}
