package top.linyuxb.lycloud.admin.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/29 14:51
 * @Desc: 节点配置表 实体
 */
@Setter
@Getter
@Entity
@Table(name = "ly_conf_node")
public class LyConfNodeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String env;
    private String app;
    @Column(name = "`key`")
    private String key;
    private String value;
    private String title;
    private Integer type;
    private String serverInfos;

    private Integer status;
    private Timestamp ctime;
    private Timestamp utime;
}
