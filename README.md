# ly-cloud

#### 介绍

ly-cloud，自定义微服务组件全家桶，支持rpc调用、客户端负载均衡器、配置中心、注册中心和网关等功能。

为解决toB项目服务端不方便引入过多第三方微服务组件，但又需要频繁进行服务内部系统间调用的问题；以及解决服务配置文件与项目隔离，在线配置灰度发布的问题，便有了这个项目，全项目几乎实现微服务组件的全部功能。

#### 软件架构

1. 项目基于jdk17，本地maven版本3.9.3（可自行测试），springboot版本3.2.3，其他依赖lombok、apache.commons、hutool和fastjson2。
2. 本项目未打包入maven中央仓库，如需使用，可Fork项目到本地，自行打包编译后使用。
3. 模块介绍：
   doc目录下ly_cloud.sql是该项目管理后台，以及配置中心和注册中心的数据库表文件。
   ly-cloud-admin是管理后台项目，用户登入该后台可查看项目注册情况，在线新增和修改各个注册项目的项目配置文件，系统自动刷新至各个业务系统，并支持灰度发布。在此说明，该模块前段页面依赖了xxl-conf，后端逻辑重写，并全部自行实现。
   ly-cloud-common是项目的公共依赖模块，rpc模块和config模块均依赖它。
   ly-cloud-config是配置中心和注册中心，rpc模块的客户端和服务端以及config模块和gateway模块均会注册到注册中心，并依赖该模块的项目均可实现分布式配置
   ly-cloud-gateway是网关模块，目前网关模块实现的功能较少，只支持路由调整、跨域、登入认证和链路日志
   ly-cloud-rpc是微服务远程调用模块，支持客户端注册和服务端注册，支持按版本调度，支持自定义注解负载均衡器，几乎实现rpc全部功能
   ly-cloud-samples是整个项目的测试模块，各个子模块也有自己的

#### 安装教程

1. 打包编译，各个模块独自打包编译，admin模块是管理后台，可独立启动

   mvn clean install -DskipTests
2. 使用过程可参考测试模块的实例，项目打包编译至私服，项目引用依赖，自行配置即可

#### 使用说明

1. xxxx
2. xxxx
3. xxxx

#### 参与贡献

1. Fork 本仓库
2. 新建 Feat_xxx 分支
3. 提交代码
4. 新建 Pull Request

#### 特技

1. 使用 Readme\_XXX.md 来支持不同的语言，例如 Readme\_en.md, Readme\_zh.md
2. Gitee 官方博客 [blog.gitee.com](https://blog.gitee.com)
3. 你可以 [https://gitee.com/explore](https://gitee.com/explore) 这个地址来了解 Gitee 上的优秀开源项目
4. [GVP](https://gitee.com/gvp) 全称是 Gitee 最有价值开源项目，是综合评定出的优秀开源项目
5. Gitee 官方提供的使用手册 [https://gitee.com/help](https://gitee.com/help)
6. Gitee 封面人物是一档用来展示 Gitee 会员风采的栏目 [https://gitee.com/gitee-stars/](https://gitee.com/gitee-stars/)
