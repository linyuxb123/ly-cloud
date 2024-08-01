CREATE
    DATABASE IF NOT EXISTS `ly_cloud` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE
    `ly_cloud`;

DROP TABLE IF EXISTS `ly_conf_env`;
CREATE TABLE `ly_conf_env`
(
    `id`               bigint       NOT NULL AUTO_INCREMENT,
    `env`              varchar(100) NOT NULL COMMENT 'Env',
    `title`            varchar(100) NOT NULL COMMENT '环境名称',
    `order`            tinyint(4)   NOT NULL DEFAULT '0' COMMENT '显示排序',
    `status`           tinyint(1)   NOT NULL DEFAULT '1' COMMENT '状态：0-无效，1-有效',
    `creator_id`       bigint       NOT NULL DEFAULT '-1' COMMENT '创建人id',
    `last_modifier_id` bigint       NOT NULL DEFAULT '-1' COMMENT '更新人id',
    `ctime`            timestamp    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `utime`            timestamp    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE INDEX `idx_env` (`env`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 comment '环境表';

DROP TABLE IF EXISTS `ly_conf_cluster`;
CREATE TABLE `ly_conf_cluster`
(
    `id`               bigint       NOT NULL AUTO_INCREMENT,
    `env`              varchar(100) NOT NULL COMMENT 'Env',
    `title`            varchar(100) NOT NULL COMMENT '集群名称',
    `cluster_key`      varchar(100) NOT NULL DEFAULT '' COMMENT '集群key',
    `cluster_ips`      varchar(512) NOT NULL DEFAULT '' COMMENT '集群ip，逗号分割',
    `order`            tinyint(4)   NOT NULL DEFAULT '0' COMMENT '显示排序',
    `status`           tinyint(1)   NOT NULL DEFAULT '1' COMMENT '状态：0-无效，1-有效',
    `creator_id`       bigint       NOT NULL DEFAULT '-1' COMMENT '创建人id',
    `last_modifier_id` bigint       NOT NULL DEFAULT '-1' COMMENT '更新人id',
    `ctime`            timestamp    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `utime`            timestamp    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE INDEX `idx_env_cluster_key` (`env`, `cluster_key`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 comment '集群表';

DROP TABLE IF EXISTS `ly_conf_project`;
CREATE TABLE `ly_conf_project`
(
    `id`               bigint       NOT NULL AUTO_INCREMENT,
    `app`              varchar(100) NOT NULL COMMENT '项目key',
    `title`            varchar(100) NOT NULL DEFAULT '' COMMENT '项目名称',
    `status`           tinyint(1)   NOT NULL DEFAULT '1' COMMENT '状态：0-无效，1-有效',
    `creator_id`       bigint       NOT NULL DEFAULT '-1' COMMENT '创建人id',
    `last_modifier_id` bigint       NOT NULL DEFAULT '-1' COMMENT '更新人id',
    `ctime`            timestamp    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `utime`            timestamp    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE INDEX `idx_app` (`app`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 comment '项目表';

DROP TABLE IF EXISTS `ly_conf_node`;
CREATE TABLE `ly_conf_node`
(
    `id`               bigint        NOT NULL AUTO_INCREMENT,
    `env`              varchar(100)  NOT NULL COMMENT 'Env',
    `app`              varchar(100)  NOT NULL COMMENT '项目key',
    `key`              varchar(200)  NOT NULL DEFAULT '' COMMENT '配置Key',
    `value`            varchar(2000) NOT NULL DEFAULT '' COMMENT '配置Value',
    `title`            varchar(100)  NOT NULL DEFAULT '' COMMENT '配置描述',
    `type`             tinyint(1)    NOT NULL DEFAULT '0' COMMENT '状态：0-无效，1-全量生效，2-指定ip生效，3-指定集群生效',
    `server_infos`     varchar(512)  NOT NULL DEFAULT '' COMMENT '服务信息（ip或集群key），逗号分割',
    `status`           tinyint(1)    NOT NULL DEFAULT '1' COMMENT '状态：0-无效，1-有效',
    `creator_id`       bigint        NOT NULL DEFAULT '-1' COMMENT '创建人id',
    `last_modifier_id` bigint        NOT NULL DEFAULT '-1' COMMENT '更新人id',
    `ctime`            timestamp     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `utime`            timestamp     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_env_app_key` (`env`, `app`, `key`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 comment '节点配置表';

DROP TABLE IF EXISTS `ly_conf_server`;
CREATE TABLE `ly_conf_server`
(
    `id`               bigint       NOT NULL AUTO_INCREMENT,
    `env`              varchar(100) NOT NULL COMMENT 'Env',
    `app`              varchar(100) NOT NULL COMMENT '服务key',
    `server_ip`        varchar(100) NOT NULL DEFAULT '' COMMENT '服务ip',
    `server_port`      varchar(100) NOT NULL DEFAULT '' COMMENT '服务端口',
    `user`             varchar(100) NOT NULL DEFAULT '' COMMENT '服务用户',
    `user_password`    varchar(100) NOT NULL DEFAULT '' COMMENT '服务用户密码',
    `active`           timestamp    NOT NULL COMMENT '活跃截止时间，自动续命',
    `weight`           int          NOT NULL DEFAULT '10' COMMENT '服务权重',
    `status`           tinyint(1)   NOT NULL DEFAULT '1' COMMENT '状态：0-无效，1-有效',
    `creator_id`       bigint       NOT NULL DEFAULT '-1' COMMENT '创建人id',
    `last_modifier_id` bigint       NOT NULL DEFAULT '-1' COMMENT '更新人id',
    `ctime`            timestamp    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `utime`            timestamp    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_env_app_ip_port` (`env`, `app`, `server_ip`, `server_port`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 comment '服务注册表';

DROP TABLE IF EXISTS `ly_cloud_user`;
CREATE TABLE `ly_cloud_user`
(
    `id`               int(11)      NOT NULL AUTO_INCREMENT,
    `username`         varchar(100) NOT NULL COMMENT '账号',
    `password`         varchar(100) NOT NULL COMMENT '密码',
    `permission`       tinyint(4)   NOT NULL DEFAULT '0' COMMENT '权限：0-普通用户、1-管理员',
    `permission_data`  varchar(1000)         DEFAULT NULL COMMENT '权限配置数据',
    `status`           tinyint(1)   NOT NULL DEFAULT '1' COMMENT '状态：0-无效，1-有效',
    `creator_id`       bigint       NOT NULL DEFAULT '-1' COMMENT '创建人id',
    `last_modifier_id` bigint       NOT NULL DEFAULT '-1' COMMENT '更新人id',
    `ctime`            timestamp    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `utime`            timestamp    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_username` (`username`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 comment '微服务用户表';

INSERT INTO `ly_conf_env` (`env`, `title`, `order`)
VALUES ('test', '测试环境', 10),
       ('pre', '预发布环境', 20),
       ('prod', '生产环境', 30);

INSERT INTO `ly_conf_cluster` (`env`, `title`, `cluster_key`, `cluster_ips`, `order`)
VALUES ('test', '测试集群_01', 'test_01', '172.16.154.1', 1),
       ('pre', '预发集群_01', 'pre_01', '172.16.154.1,192.168.31.44', 2),
       ('prod', '生产集群_01', 'prod_01', '172.16.154.1,127.0.0.1', 3);

INSERT INTO `ly_conf_project` (`app`, `title`)
VALUES ('test_01', '示例项目01'),
       ('test_02', '示例项目02');

INSERT INTO `ly_conf_node` (`env`, `app`, `key`, `value`, `title`, `type`, `server_infos`)
VALUES ('test', 'test_01', 'default.key01', '1', '测试配置01', '1', ''),
       ('test', 'test_01', 'default.key02', '02', '测试配置02', '1', ''),
       ('pre', 'test_02', 'default.key02', 'test', '测试配置test', '1', ''),
       ('test', 'test_01', 'default.key01', '1', '测试配置01', '2', '127.0.0.1,172.16.154.1'),
       ('test', 'test_01', 'default.key02', '改新值', '测试配置02', '1', ''),
       ('test', 'test_01', 'user.name', '张三', '用户名称', '2', '172.16.154.1'),
       ('test', 'test_01', 'user.age', '45', '用户年龄', '1', ''),
       ('test', 'test_01', 'user.marry', 'true', '用户是否结婚', '1', ''),
       ('test', 'test_01', 'server.port', '8090', '服务端口', '2', '172.16.154.1'),
       ('test', 'test_01', 'spring.application.name', 'ly-config-demo-client', '服务名称', '2', '172.16.154.1'),
       ('test', 'test_01', 'spring.datasource.url',
        'jdbc:mysql://localhost:3306/hhevaluation?useUnicode=true&characterEncoding=utf8&zeroDateTimeBehavior=convertToNull&useSSL=true&serverTimezone=GMT%2B8&autoReconnect=true&failOverReadOnly=false',
        '数据库地址', '3', 'test_01'),
       ('test', 'test_01', 'spring.datasource.username', 'root', '数据库用户名', '3', 'test_01'),
       ('test', 'test_01', 'spring.datasource.password', 'hfb568326', '数据库密码', '3', 'test_01'),
       ('test', 'test_01', 'spring.jpa.hibernate.ddl-auto', 'update', 'jpa配置', '3', 'test_01'),
       ('test', 'test_01', 'spring.jpa.hibernate.naming.physical-strategy',
        'org.hibernate.boot.model.naming.CamelCaseToUnderscoresNamingStrategy', 'jpa自动映射驼峰配置', '3', 'test_01'),
       ('test', 'test_01', 'spring.jpa.show-sql', 'true', 'jpa日志配置', '3', 'test_01');

INSERT INTO `ly_cloud_user` (`username`, `password`, `permission`, `permission_data`)
VALUES ('admin', 'e10adc3949ba59abbe56e057f20f883e', 1, NULL),
       ('user', 'e10adc3949ba59abbe56e057f20f883e', 0, 'default#test,default#ppe');


