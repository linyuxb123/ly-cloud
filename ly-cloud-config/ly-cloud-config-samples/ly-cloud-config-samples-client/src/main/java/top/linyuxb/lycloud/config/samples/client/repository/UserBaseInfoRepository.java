package top.linyuxb.lycloud.config.samples.client.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import top.linyuxb.lycloud.config.samples.client.entity.UserBaseInfoEntity;

/**
 * Created by Intellij IDEA.
 *
 * @Author: linyuxb
 * @Date: 2024/6/14 11:03
 * @Desc:
 */
@Repository
public interface UserBaseInfoRepository extends JpaRepository<UserBaseInfoEntity,Long>, JpaSpecificationExecutor<UserBaseInfoEntity> {
}
