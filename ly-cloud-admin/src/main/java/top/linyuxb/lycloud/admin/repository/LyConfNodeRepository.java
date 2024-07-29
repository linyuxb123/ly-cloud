package top.linyuxb.lycloud.admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import top.linyuxb.lycloud.admin.entity.LyConfNodeEntity;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/29 14:58
 * @Desc:
 */
@Repository
public interface LyConfNodeRepository extends JpaRepository<LyConfNodeEntity, Integer>, JpaSpecificationExecutor<LyConfNodeEntity> {
    /**
     * 配置查询
     *
     * @param env
     * @param key
     * @return
     */
    LyConfNodeEntity findByEnvAndKey(String env, String key);

    /**
     * 配置删除
     *
     * @param env
     * @param key
     * @return
     */
    @Modifying
    @Transactional
    @Query(value = "UPDATE ly_conf_node SET status = 0 WHERE env = ?1 and `key` = ?2 and status = 1", nativeQuery = true)
    Integer deleteByEnvAndKey(String env, String key);
}
