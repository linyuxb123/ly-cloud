package top.linyuxb.lycloud.common.mapper;

import org.springframework.jdbc.core.RowMapper;
import top.linyuxb.lycloud.common.po.LyConfigClusterPo;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/6/17 14:16
 * @Desc:
 */
public class LyConfigClusterMapper implements RowMapper<LyConfigClusterPo> {
    @Override
    public LyConfigClusterPo mapRow(ResultSet rs, int rowNum) throws SQLException {
        return LyConfigClusterPo.builder()
                .id(rs.getLong("id"))
                .env(rs.getString("env"))
                .title(rs.getString("title"))
                .clusterKey(rs.getString("cluster_key"))
                .clusterIps(rs.getString("cluster_ips"))
                .order(rs.getInt("order"))
                .status(rs.getInt("status"))
                .creatorId(rs.getLong("creator_id"))
                .lastModifierId(rs.getLong("last_modifier_id"))
                .ctime(rs.getTimestamp("ctime"))
                .utime(rs.getTimestamp("utime"))
                .build();
    }
}
