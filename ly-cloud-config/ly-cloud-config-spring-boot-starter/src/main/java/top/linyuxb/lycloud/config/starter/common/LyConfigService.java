package top.linyuxb.lycloud.config.starter.common;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.system.SystemUtil;
import lombok.extern.slf4j.Slf4j;
import top.linyuxb.lycloud.config.starter.dto.LyConfigServerDto;
import top.linyuxb.lycloud.config.starter.mapper.LyConfigNodeMapper;
import top.linyuxb.lycloud.config.starter.mapper.LyConfigServerMapper;
import top.linyuxb.lycloud.config.starter.po.LyConfigNodePo;
import top.linyuxb.lycloud.config.starter.po.LyConfigServerPo;
import top.linyuxb.lycloud.config.starter.properties.LyConfigProperties;
import top.linyuxb.lycloud.config.starter.utils.InetAddressUtil;
import top.linyuxb.lycloud.config.starter.utils.StringToTypeConverterUtil;

import java.sql.Types;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/6/13 15:36
 * @Desc: ly-config 公共配置
 */
@Slf4j
public class LyConfigService {
    /**
     * 存放属性和spring bean 映射
     */
    private static final Map<String, List<LyConfigServerDto>> servers = new HashMap<>();
    /**
     * 存放配置中心，配置内容，无变化则不更新
     */
    private static final Map<String, Object> configMap = new HashMap<>();
    /**
     * 存放注册中心 数据库id
     */
    private static final List<Long> dbIdList = new ArrayList<>();

    /**
     * 添加属性服务映射
     *
     * @param key
     * @param lyConfigServerDto
     */
    public static void saveServer(String key, LyConfigServerDto lyConfigServerDto) {
        List<LyConfigServerDto> orDefault = servers.getOrDefault(key, new ArrayList<>());
        orDefault.add(lyConfigServerDto);
        servers.put(key, orDefault);
    }

    /**
     * 获取属性服务
     *
     * @param key
     * @return
     */
    public static List<LyConfigServerDto> getServer(String key) {
        return servers.getOrDefault(key, new ArrayList<>());
    }

    /**
     * 获取全量服务
     *
     * @return
     */
    public static Map<String, List<LyConfigServerDto>> getAllServer() {
        return servers;
    }

    /**
     * 设置属性值
     *
     * @param lyConfigServerDto
     */
    public static void setValue(LyConfigServerDto lyConfigServerDto) {
        String thisKey = lyConfigServerDto.getKey();
        if (Objects.nonNull(lyConfigServerDto.getDefaultValue())) {
            thisKey = thisKey + ":" + lyConfigServerDto.getDefaultValue();
        }
        if (configMap.containsKey(thisKey)) {
            doSetValue(lyConfigServerDto, configMap.get(thisKey));
            return;
        }
        String sql = "SELECT * FROM ly_conf_node where `status` = 1 and `type` != 0 and `env` = ? and `app` = ? " +
                "and `key` = ? order by `id` desc;";
        List<LyConfigNodePo> query = LyConfigJdbcService.getJdbcTemplate().query(sql,
                new Object[]{lyConfigServerDto.getEnv(), lyConfigServerDto.getApp(), lyConfigServerDto.getKey()},
                new int[]{Types.VARCHAR, Types.VARCHAR, Types.VARCHAR},
                new LyConfigNodeMapper());
        // 赋值默认值
        Object value = lyConfigServerDto.getDefaultValue();
        for (LyConfigNodePo lyConfigNodePo : query) {
            // 指定ip
            if (lyConfigNodePo.getType() == 1 &&
                    lyConfigNodePo.getServerIp().contains(SystemUtil.getHostInfo().getAddress())) {
                value = StringToTypeConverterUtil.convertStringToType(
                        lyConfigServerDto.getField().getType(), lyConfigNodePo.getValue());
                break;
            }
            // 全量生效
            if (lyConfigNodePo.getType() == 2) {
                value = StringToTypeConverterUtil.convertStringToType(
                        lyConfigServerDto.getField().getType(), lyConfigNodePo.getValue());
                break;
            }
        }
        if (Objects.nonNull(value)) {
            configMap.put(thisKey, value);
            doSetValue(lyConfigServerDto, value);
        }
    }

    /**
     * 全量更新属性值
     */
    public static void updateValues(LyConfigProperties lyRpcClientProperties) {
        String sql = "SELECT * FROM ly_conf_node where `status` = 1 and `type` != 0 and `env` = ? and `app` = ? " +
                "order by `id` desc;";
        List<LyConfigNodePo> query = LyConfigJdbcService.getJdbcTemplate().query(sql,
                new Object[]{lyRpcClientProperties.getEnv(), lyRpcClientProperties.getApp()},
                new int[]{Types.VARCHAR, Types.VARCHAR},
                new LyConfigNodeMapper()
        );
        Map<String, String> valueMap = new HashMap<>();
        query.stream()
                .collect(Collectors.groupingBy(LyConfigNodePo::getKey))
                .forEach((key, val) -> {
                    val.sort(Comparator.comparing(LyConfigNodePo::getId).reversed());
                    String value = null;
                    for (LyConfigNodePo lyConfigNodePo : val) {
                        // 指定ip
                        if (lyConfigNodePo.getType() == 1 &&
                                lyConfigNodePo.getServerIp().contains(SystemUtil.getHostInfo().getAddress())) {
                            value = lyConfigNodePo.getValue();
                            break;
                        }
                        // 全量生效
                        if (lyConfigNodePo.getType() == 2) {
                            value = lyConfigNodePo.getValue();
                            break;
                        }
                    }
                    if (StrUtil.isNotBlank(value)) {
                        valueMap.put(key, value);
                    }
                });
        servers.forEach((key, val) -> {
            // 当存在值时尝试替换、配置丢失，保持原数据
            if (valueMap.containsKey(key)) {
                Object value = StringToTypeConverterUtil.convertStringToType(
                        val.get(0).getField().getType(), valueMap.get(key));
                for (LyConfigServerDto lyConfigServerDto : val) {
                    String thisKey = lyConfigServerDto.getKey();
                    if (Objects.nonNull(lyConfigServerDto.getDefaultValue())) {
                        thisKey = thisKey + ":" + lyConfigServerDto.getDefaultValue();
                    }
                    if (configMap.containsKey(thisKey) && Objects.equals(value, configMap.get(thisKey))) {
                        continue;
                    }
                    configMap.put(thisKey, value);
                    doSetValue(lyConfigServerDto, value);
                }
            }
        });
    }

    /**
     * 反射修改spring bean 属性
     *
     * @param lyConfigServerDto
     * @param value
     */
    private static void doSetValue(LyConfigServerDto lyConfigServerDto, Object value) {
        try {
            lyConfigServerDto.getField().setAccessible(true);
            lyConfigServerDto.getField().set(lyConfigServerDto.getBean(), value);
        } catch (Exception e) {
            log.error("LyConfigCommon setValue", e);
        }
    }

    /* ------------------------以上为配置中心，以下为注册中心---------------------------- */

    /**
     * 注册服务 续命
     *
     * @param lyRpcClientProperties
     * @param port
     */
    public static void register(LyConfigProperties lyRpcClientProperties, String port) {
        // 1、缓存id存在，更新注册信息
        if (!dbIdList.isEmpty()) {
            doUpdate(lyRpcClientProperties);
            return;
        }

        String address = SystemUtil.getHostInfo().getAddress();
        if (lyRpcClientProperties.getRegisterType() == 2) {
            address = InetAddressUtil.getPublicAddress();
        }
        String sql = "SELECT * FROM ly_conf_server where `env` = ? and `app` = ? and `server_ip` = ? " +
                "and `server_port` = ? order by `id` desc limit 1;";
        List<LyConfigServerPo> lyConfigNodePos = LyConfigJdbcService.getJdbcTemplate()
                .query(sql,
                        new Object[]{lyRpcClientProperties.getEnv(), lyRpcClientProperties.getApp(), address, port},
                        new int[]{Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR},
                        new LyConfigServerMapper());
        //2、没有记录、新增注册信息
        if (CollUtil.isEmpty(lyConfigNodePos)) {
            String saveSql = "INSERT INTO ly_conf_server (`env`,`app`,`server_ip`,`server_port`,`active`,`weight`) " +
                    "VALUES ( ?, ?, ?, ?, ?, ?);";
            int update = LyConfigJdbcService.getJdbcTemplate().update(saveSql,
                    new Object[]{lyRpcClientProperties.getEnv(), lyRpcClientProperties.getApp(), address, port,
                            DateUtil.offsetMinute(DateUtil.date(), lyRpcClientProperties.getActive()), lyRpcClientProperties.getWeight()},
                    new int[]{Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.TIMESTAMP, Types.INTEGER}
            );
            if (update < 1) {
                log.error("[LyConfigService register] [INSERT error]");
            }
            return;
        }

        // 3、存在记录，缓存id，更新注册信息
        dbIdList.add(0, lyConfigNodePos.get(0).getId());
        doUpdate(lyRpcClientProperties);
    }

    /**
     * 执行服务更新
     *
     * @param lyRpcClientProperties
     */
    private static void doUpdate(LyConfigProperties lyRpcClientProperties) {
        String editSql = "UPDATE ly_conf_server set `active` = ?, `weight` = ? where `id` = ?";
        int update = LyConfigJdbcService.getJdbcTemplate().update(editSql,
                new Object[]{DateUtil.offsetMinute(DateUtil.date(), lyRpcClientProperties.getActive()),
                        lyRpcClientProperties.getWeight(), dbIdList.get(0)},
                new int[]{Types.TIMESTAMP, Types.INTEGER, Types.BIGINT}
        );
        if (update < 1) {
            log.error("[LyConfigService register] [UPDATE error]");
        }
    }
}
