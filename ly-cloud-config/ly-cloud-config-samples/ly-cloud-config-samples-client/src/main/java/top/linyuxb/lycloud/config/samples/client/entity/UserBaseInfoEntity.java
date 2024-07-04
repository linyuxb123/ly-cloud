package top.linyuxb.lycloud.config.samples.client.entity;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/6/14 10:59
 * @Desc:
 */

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;

@Setter
@Getter
@Entity
@Table(name = "user_base_info")
public class UserBaseInfoEntity {
    @Id
    private Long id;
    private String evaluatorId;
    private String nameEn;
    private String email;
    private String tele;
    private String avatar;
    private String enterTime;
    private String thirdId;
    private String openId;
    private Integer status;
    private Timestamp ctime;
    private Timestamp utime;
    private String opuid;
    private String cuid;
}
