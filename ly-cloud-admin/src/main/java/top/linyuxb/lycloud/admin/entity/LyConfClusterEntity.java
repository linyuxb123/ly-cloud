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
 * @Desc: 集群表 实体
 */
@Setter
@Getter
@Entity
@Table(name = "ly_conf_cluster")
public class LyConfClusterEntity {
    @Id
    private Integer id;
    private String env;
    private String clusterKey;
    private String clusterIps;

    @Column(name = "`order`")
    private Integer order;
    private Integer status;
    private Timestamp ctime;
    private Timestamp utime;
}
