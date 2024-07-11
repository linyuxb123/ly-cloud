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
@Table(name = "xxl_conf_node_msg")
public class XxlConfNodeMsgEntity {
    @Id
    private Integer id;
    private Date addtime;
    private String env;
    private String key;
    private String value;
}
