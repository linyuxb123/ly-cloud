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
 * @Date: 2024/7/29 14:43
 * @Desc: 集群表 实体
 */
@Setter
@Getter
@Entity
@Table(name = "ly_conf_cluster")
public class LyConfClusterEntity extends BaseEntity{
    private String env;
    private String title;
    private String clusterKey;
    private String clusterIps;

    @Column(name = "`order`")
    private Integer order;
}
