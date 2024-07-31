//package top.linyuxb.lycloud.config.starter.mapper;
//
//import org.springframework.jdbc.core.RowMapper;
//import top.linyuxb.lycloud.config.starter.po.LyConfigProjectPo;
//
//import java.sql.ResultSet;
//import java.sql.SQLException;
//
///**
// * Created by Intellij IDEA.
// *
// * @Author: linyuxb
// * @Date: 2024/6/17 14:20
// * @Desc:
// */
//public class LyConfigProjectMapper implements RowMapper<LyConfigProjectPo> {
//    @Override
//    public LyConfigProjectPo mapRow(ResultSet rs, int rowNum) throws SQLException {
//        return LyConfigProjectPo.builder()
//                .id(rs.getLong("id"))
//                .app(rs.getString("app"))
//                .title(rs.getString("title"))
//                .status(rs.getInt("status"))
//                .ctime(rs.getTimestamp("ctime"))
//                .utime(rs.getTimestamp("utime"))
//                .build();
//    }
//}
