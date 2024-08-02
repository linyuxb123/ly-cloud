package top.linyuxb.lycloud.admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.NoRepositoryBean;
import top.linyuxb.lycloud.admin.entity.BaseEntity;

import java.util.List;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/8/2 11:27
 * @Desc:
 */
@NoRepositoryBean
public interface LyBaseRepository<T extends BaseEntity, ID> extends JpaRepository<T, ID>, JpaSpecificationExecutor<T> {
    /**
     * 根据状态全量查询
     *
     * @param status
     * @return
     */
    List<T> findByStatusOrderByIdDesc(Integer status);

    /**
     * 通过id和状态查询
     *
     * @param id
     * @param status
     * @return
     */
    T findByIdAndStatus(Long id, Integer status);
}
