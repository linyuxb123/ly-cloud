package top.linyuxb.lycloud.config.samples.client.config;

import lombok.Data;
import org.springframework.stereotype.Component;
import top.linyuxb.lycloud.config.starter.annotation.LyConfigurationProperties;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/3 11:41
 * @Desc:
 */
@Data
@Component
@LyConfigurationProperties(prefix = "user")
public class UserConfig {
    private String name;
    private Integer age;
    private Boolean marry;
}
