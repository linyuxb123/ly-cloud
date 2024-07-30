package top.linyuxb.lycloud.admin.constant;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/30 11:46
 * @Desc:
 */
public enum StatusEnum {
    VALID("有效", 1),
    INVALID("无效", 0);

    StatusEnum(String desc, int type) {
        this.desc = desc;
        this.type = type;
    }

    private String desc;
    private Integer type;

    public int getType() {
        return this.type;
    }
}
