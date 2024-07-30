package top.linyuxb.lycloud.admin.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/29 14:47
 * @Desc: 项目表 实体
 */
@Setter
@Getter
@Entity
@Table(name = "ly_conf_project")
public class LyConfProjectEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String app;
    private String title;

    private Integer status;
    private Timestamp ctime;
    private Timestamp utime;
}
