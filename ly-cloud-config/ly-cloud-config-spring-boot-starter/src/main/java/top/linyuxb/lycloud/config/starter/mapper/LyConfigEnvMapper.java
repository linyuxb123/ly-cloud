//package top.linyuxb.lycloud.config.starter.mapper;
//
//import org.springframework.jdbc.core.RowMapper;
//import top.linyuxb.lycloud.config.starter.po.LyConfigEnvPo;
//
//import java.sql.ResultSet;
//import java.sql.SQLException;
//
///**
// * Created by Intellij IDEA.
// *
// * @Author: linyuxb
// * @Date: 2024/6/17 14:16
// * @Desc:
// */
//public class LyConfigEnvMapper implements RowMapper<LyConfigEnvPo> {
//    @Override
//    public LyConfigEnvPo mapRow(ResultSet rs, int rowNum) throws SQLException {
//        return LyConfigEnvPo.builder()
//                .id(rs.getLong("id"))
//                .env(rs.getString("env"))
//                .title(rs.getString("title"))
//                .status(rs.getInt("status"))
//                .ctime(rs.getTimestamp("ctime"))
//                .utime(rs.getTimestamp("utime"))
//                .build();
//    }
//}
