package top.linyuxb.lycloud.config.starter.annotation;

import java.lang.annotation.*;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/3 10:40
 * @Desc: ly-config spring bean 参数注解
 */
@Inherited
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface LyConfigurationProperties {
    /**
     * 类配置前缀，默认空
     *
     * @return
     */
    String prefix() default "";
}
