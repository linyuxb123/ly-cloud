package top.linyuxb.lycloud.rpc.starter.annotation;

import java.lang.annotation.*;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/6/3 17:51
 * @Desc: rpc 客户端注入注解
 */
@Inherited
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface LyRpcReference {
    /**
     * 标记服务版本 默认空，服务端默认获取的第一个服务处理逻辑
     *
     * @return
     */
    String version() default "";
}
