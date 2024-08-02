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
 * @Date: 2024/7/29 14:54
 * @Desc: 服务注册表 实体
 */
@Setter
@Getter
@Entity
@Table(name = "ly_conf_server")
public class LyConfServerEntity extends BaseEntity{
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
    private String env;
    private String app;
    private String serverIp;
    private String serverPort;
    @Column(name = "`user`")
    private String user;
    private String userPassword;
    private Timestamp active;
    private Integer weight;
}
