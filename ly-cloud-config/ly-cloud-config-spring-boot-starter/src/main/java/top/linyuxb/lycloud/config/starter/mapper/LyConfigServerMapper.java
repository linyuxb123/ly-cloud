//package top.linyuxb.lycloud.config.starter.mapper;
//
//import org.springframework.jdbc.core.RowMapper;
//import top.linyuxb.lycloud.config.starter.po.LyConfigServerPo;
//
//import java.sql.ResultSet;
//import java.sql.SQLException;
//
///**
// * Created by Intellij IDEA.
// *
// * @Author: linyuxb
// * @Date: 2024/6/17 14:21
// * @Desc:
// */
//public class LyConfigServerMapper implements RowMapper<LyConfigServerPo> {
//    @Override
//    public LyConfigServerPo mapRow(ResultSet rs, int rowNum) throws SQLException {
//        return LyConfigServerPo.builder()
//                .id(rs.getLong("id"))
//                .env(rs.getString("env"))
//                .app(rs.getString("app"))
//                .serverIp(rs.getString("server_ip"))
//                .serverPort(rs.getString("server_port"))
//                .active(rs.getTimestamp("active"))
//                .weight(rs.getInt("weight"))
//                .status(rs.getInt("status"))
//                .ctime(rs.getTimestamp("ctime"))
//                .utime(rs.getTimestamp("utime"))
//                .build();
//    }
//}
