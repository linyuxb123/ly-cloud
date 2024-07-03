package top.linyuxb.lycloud.rpc.starter.annotation;

import java.lang.annotation.*;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/6/3 17:51
 * @Desc: rpc 服务端版本注解
 */
@Inherited
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface LyRpcVersion {
    /**
     * 标记服务版本
     *
     * @return
     */
    String version();
}
