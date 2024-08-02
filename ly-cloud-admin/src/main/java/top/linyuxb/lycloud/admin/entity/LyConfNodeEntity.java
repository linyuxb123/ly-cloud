package top.linyuxb.lycloud.admin.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicUpdate;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import top.linyuxb.lycloud.admin.config.CustomEntityAuditingListener;

import java.sql.Timestamp;
import java.time.LocalDateTime;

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
public class LyConfNodeEntity extends BaseEntity{
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
    private String env;
    private String app;
    @Column(name = "`key`")
    private String key;
    private String value;
    private String title;
    private Integer type;
    private String serverInfos;
}
