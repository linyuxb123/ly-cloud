package top.linyuxb.lycloud.admin.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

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
@Table(name = "xxl_conf_node_log")
public class XxlConfNodeLogEntity {
    @Id
    private Integer id;
    private String env;
    private String key;			// 配置Key
    private String title;		// 配置描述
    private String value;		// 配置Value
    private Date addtime;		// 操作时间
    private String optuser;		// 操作人
}
