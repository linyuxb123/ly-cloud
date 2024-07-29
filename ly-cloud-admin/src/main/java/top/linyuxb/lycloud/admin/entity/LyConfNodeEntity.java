package top.linyuxb.lycloud.admin.entity;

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
 * @Date: 2024/7/29 14:51
 * @Desc: 节点配置表 实体
 */
@Setter
@Getter
@Entity
@Table(name = "ly_conf_node")
public class LyConfNodeEntity {
    @Id
    private Integer id;
    private String env;
    private String app;
    private String key;
    private String value;
    private String title;
    private Integer type;
    private String serverInfos;

    private Integer status;
    private Timestamp ctime;
    private Timestamp utime;
}
