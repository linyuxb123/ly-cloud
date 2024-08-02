package top.linyuxb.lycloud.admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import top.linyuxb.lycloud.admin.entity.LyConfEnvEntity;
import top.linyuxb.lycloud.admin.entity.LyConfServerEntity;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/29 14:58
 * @Desc:
 */
@Repository
public interface LyConfServerRepository extends LyBaseRepository<LyConfServerEntity, Long> {
    /**
     * 编辑服务状态
     *
     * @param id
     * @param status
     * @param weight
     * @return
     */
    @Modifying
    @Transactional
    @Query(value = "UPDATE ly_conf_server SET status = ?2, weight = ?3 WHERE id = ?1 ", nativeQuery = true)
    Integer editServer(Long id, Integer status, Integer weight);
}
