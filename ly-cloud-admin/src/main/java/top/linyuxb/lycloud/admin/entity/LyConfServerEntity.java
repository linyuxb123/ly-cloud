package top.linyuxb.lycloud.admin.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/29 14:54
 * @Desc: 服务注册表 实体
 */
@Setter
@Getter
@Entity
@Table(name = "ly_conf_server")
public class LyConfServerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String env;
    private String app;
    private String server_ip;
    private String server_port;
    private Timestamp active;
    private Integer weight;

    private Integer status;
    private Timestamp ctime;
    private Timestamp utime;
}
