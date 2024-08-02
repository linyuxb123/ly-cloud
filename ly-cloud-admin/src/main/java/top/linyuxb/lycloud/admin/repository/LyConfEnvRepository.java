package top.linyuxb.lycloud.admin.repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import top.linyuxb.lycloud.admin.entity.LyConfEnvEntity;

import java.util.List;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/7/29 14:58
 * @Desc:
 */
@Repository
public interface LyConfEnvRepository extends BaseRepository<LyConfEnvEntity, Long> {
    /**
     * 环境查询
     *
     * @param env
     * @return
     */
    LyConfEnvEntity findByEnv(String env);

    /**
     * 排序查询
     * @param status
     * @return
     */
    List<LyConfEnvEntity> findByStatusOrderByOrderDesc(Integer status);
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
