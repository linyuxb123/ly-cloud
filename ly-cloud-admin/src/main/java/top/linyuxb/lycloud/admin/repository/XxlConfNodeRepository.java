package top.linyuxb.lycloud.admin.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import top.linyuxb.lycloud.admin.entity.XxlConfNodeEntity;

import java.util.List;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/11 14:12
 * @Desc:
 */
@Repository
public interface XxlConfNodeRepository extends JpaRepository<XxlConfNodeEntity, Integer>, JpaSpecificationExecutor<XxlConfNodeEntity> {

    XxlConfNodeEntity findByEnvAndKey(String env, String key);

//    @Query(value = "SELECT * FROM xxl_conf_node LIMIT :start , :end", nativeQuery = true)
//    List<XxlConfNodeEntity> findLimit(@Param("start") int start, @Param("end") int end);

    Integer deleteByEnvAndKey(String env, String key);
}
