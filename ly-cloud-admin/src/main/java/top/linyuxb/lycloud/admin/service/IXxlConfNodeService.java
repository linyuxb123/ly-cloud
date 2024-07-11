package top.linyuxb.lycloud.admin.service;

import top.linyuxb.lycloud.admin.core.util.ReturnT;
import org.springframework.web.context.request.async.DeferredResult;
import top.linyuxb.lycloud.admin.entity.XxlConfNodeEntity;
import top.linyuxb.lycloud.admin.entity.XxlConfUserEntity;

import java.util.List;
import java.util.Map;

/**
 * @author xuxueli 2015-9-4 18:19:52
 */
public interface IXxlConfNodeService {

	public boolean ifHasProjectPermission(XxlConfUserEntity loginUser, String loginEnv, String appname);

	public Map<String,Object> pageList(int offset,
									   int pagesize,
									   String appname,
									   String key,
									   XxlConfUserEntity loginUser,
									   String loginEnv);

	public ReturnT<String> delete(String key, XxlConfUserEntity loginUser, String loginEnv);

	public ReturnT<String> add(XxlConfNodeEntity xxlConfNode, XxlConfUserEntity loginUser, String loginEnv);

	public ReturnT<String> update(XxlConfNodeEntity xxlConfNode, XxlConfUserEntity loginUser, String loginEnv);

    /*ReturnT<String> syncConf(String appname, XxlConfUser loginUser, String loginEnv);*/


    // ---------------------- rest api ----------------------

    public ReturnT<Map<String, String>> find(String accessToken, String env, List<String> keys);

    public DeferredResult<ReturnT<String>> monitor(String accessToken, String env, List<String> keys);

}
