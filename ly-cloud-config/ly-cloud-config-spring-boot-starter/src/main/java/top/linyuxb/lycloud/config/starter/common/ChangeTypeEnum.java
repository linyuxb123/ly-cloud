package top.linyuxb.lycloud.config.starter.common;

import lombok.Getter;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/31 11:27
 * @Desc: 监听改变类型
 */
@Getter
public enum ChangeTypeEnum {
    ANY("任何改变"),
    ALL("全部改变");

    ChangeTypeEnum(String desc) {
        this.desc = desc;
    }

    private final String desc;

}
