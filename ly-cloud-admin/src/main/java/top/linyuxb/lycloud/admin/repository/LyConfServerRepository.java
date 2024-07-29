package top.linyuxb.lycloud.admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import top.linyuxb.lycloud.admin.entity.LyConfServerEntity;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/29 14:58
 * @Desc:
 */
@Repository
public interface LyConfServerRepository extends JpaRepository<LyConfServerEntity, Integer>, JpaSpecificationExecutor<LyConfServerEntity> {
}
