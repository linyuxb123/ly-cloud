package top.linyuxb.lycloud.admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import top.linyuxb.lycloud.admin.entity.XxlConfProjectEntity;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/11 14:12
 * @Desc:
 */
@Repository
public interface XxlConfProjectRepository extends JpaRepository<XxlConfProjectEntity, Integer>, JpaSpecificationExecutor<XxlConfProjectEntity> {

    XxlConfProjectEntity findByAppname(String appName);

    Integer deleteByAppname(String appName);
}
