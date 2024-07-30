package top.linyuxb.lycloud.admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import top.linyuxb.lycloud.admin.entity.LyConfEnvEntity;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/29 14:58
 * @Desc:
 */
@Repository
public interface LyConfEnvRepository extends JpaRepository<LyConfEnvEntity, Long>, JpaSpecificationExecutor<LyConfEnvEntity> {
    /**
     * 环境查询
     *
     * @param env
     * @return
     */
    LyConfEnvEntity findByEnv(String env);

    /**
     * 通过id和状态查询
     *
     * @param id
     * @param status
     * @return
     */
    LyConfEnvEntity findByIdAndStatus(Long id, Integer status);

    /**
     * 环境删除
     *
     * @param env
     * @return
     */
    @Modifying
    @Transactional
    @Query(value = "UPDATE ly_conf_env SET status = 0 WHERE env = ?1 and status = 1", nativeQuery = true)
    Integer deleteByEnv(String env);
}
