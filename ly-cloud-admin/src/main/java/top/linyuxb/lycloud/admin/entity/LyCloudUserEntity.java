package top.linyuxb.lycloud.admin.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;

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
public class LyCloudUserEntity {
    @Id
    private Integer id;
    private String username;
    private String password;
    private Integer permission;
    private String permissionData;
    private Integer status;
    private Timestamp ctime;
    private Timestamp utime;
}
