CREATE
DATABASE IF NOT EXISTS `ly_config` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE
`ly_config`;

DROP TABLE IF EXISTS `ly_conf_env`;
CREATE TABLE `ly_conf_env`
(
    `id`    bigint       NOT NULL AUTO_INCREMENT,
    `env`   varchar(100) NOT NULL COMMENT 'Env',
    `title` varchar(100) NOT NULL COMMENT '环境名称',
    `order` tinyint(4) NOT NULL DEFAULT '0' COMMENT '显示排序',
    `status`      tinyint(1) NOT NULL DEFAULT '1' COMMENT '状态：0-无效，1-有效',
    `ctime` timestamp    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `utime` timestamp    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE INDEX `idx_env` (`env`)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 comment '环境表';

DROP TABLE IF EXISTS `ly_conf_project`;
CREATE TABLE `ly_conf_project`
(
    `id`    bigint       NOT NULL AUTO_INCREMENT,
    `app`   varchar(100) NOT NULL COMMENT '项目key',
    `title` varchar(100) NOT NULL DEFAULT '' COMMENT '项目名称',
    `status`      tinyint(1) NOT NULL DEFAULT '1' COMMENT '状态：0-无效，1-有效',
    `ctime` timestamp    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `utime` timestamp    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE INDEX `idx_app` (`app`)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 comment '项目表';

DROP TABLE IF EXISTS `ly_conf_node`;
CREATE TABLE `ly_conf_node`
(
    `id`        bigint        NOT NULL AUTO_INCREMENT,
    `env`       varchar(100)  NOT NULL COMMENT 'Env',
    `app`       varchar(100)  NOT NULL COMMENT '项目key',
    `key`       varchar(200)  NOT NULL DEFAULT '' COMMENT '配置Key',
    `value`     varchar(2000) NOT NULL DEFAULT '' COMMENT '配置Value',
    `title`     varchar(100)  NOT NULL DEFAULT '' COMMENT '配置描述',
    `type`      tinyint(1) NOT NULL DEFAULT '0' COMMENT '状态：0-无效，1-指定ip生效，2-全量生效',
    `server_ip` varchar(100)  NOT NULL DEFAULT '' COMMENT '服务ip，逗号分割',
    `status`    tinyint(1) NOT NULL DEFAULT '1' COMMENT '状态：0-无效，1-有效',
    `ctime`     timestamp     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `utime`     timestamp     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY         `idx_env_app` (`env`, `app`)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 comment '节点配置表';

DROP TABLE IF EXISTS `ly_conf_server`;
CREATE TABLE `ly_conf_server`
(
    `id`          bigint       NOT NULL AUTO_INCREMENT,
    `env`         varchar(100) NOT NULL COMMENT 'Env',
    `app`         varchar(100) NOT NULL COMMENT '服务key',
    `server_ip`   varchar(100) NOT NULL DEFAULT '' COMMENT '服务ip',
    `server_port` varchar(100) NOT NULL DEFAULT '' COMMENT '服务端口',
    `active`      timestamp    NOT NULL COMMENT '活跃截止时间，自动续命',
    `weight`      int          NOT NULL DEFAULT '10' COMMENT '服务权重',
    `status`      tinyint(1) NOT NULL DEFAULT '1' COMMENT '状态：0-无效，1-有效',
    `ctime`       timestamp    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `utime`       timestamp    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 comment '服务注册表';

INSERT INTO `ly_conf_env` (`env`, `title`, `order`)
VALUES ('test', '测试环境', 1),
       ('pre', '预发布环境', 2),
       ('prod', '生产环境', 3);

INSERT INTO `ly_conf_project` (`app`, `title`)
VALUES ('test_01', '示例项目01'),
       ('test_02', '示例项目02');

INSERT INTO `ly_conf_node` (`env`, `app`, `key`, `value`, `title`)
VALUES ('test', 'test_01', 'default.key01', '1', '测试配置01'),
       ('test', 'test_01', 'default.key02', '02', '测试配置02'),
       ('pre', 'test_02', 'default.key02', 'test', '测试配置test');


