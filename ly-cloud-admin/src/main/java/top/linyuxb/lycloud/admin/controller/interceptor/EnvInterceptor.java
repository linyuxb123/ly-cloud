package top.linyuxb.lycloud.admin.controller.interceptor;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.context.request.WebRequestInterceptor;
import org.springframework.web.servlet.handler.WebRequestHandlerInterceptorAdapter;
import top.linyuxb.lycloud.admin.core.util.CookieUtil;
import org.springframework.stereotype.Component;
import top.linyuxb.lycloud.admin.entity.XxlConfEnvEntity;
import top.linyuxb.lycloud.admin.repository.XxlConfEnvRepository;

import java.util.List;

/**
 * push cookies to model as cookieMap
 * @author xuxueli 2015-12-12 18:09:04
 */
@Component
public class EnvInterceptor extends WebRequestHandlerInterceptorAdapter {

	public static final String CURRENT_ENV = "LY_CLOUD_CURRENT_ENV";

	@Resource
	private XxlConfEnvRepository xxlConfEnvRepository;

	public EnvInterceptor(WebRequestInterceptor requestInterceptor) {
		super(requestInterceptor);
	}

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

		// env list
		List<XxlConfEnvEntity> envList = xxlConfEnvRepository.findAll();
		if (envList==null || envList.size()==0) {
			throw new RuntimeException("系统异常，获取Env数据失败");
		}

		// current env
		String currentEnv = envList.get(0).getEnv();
		String currentEnvCookie = CookieUtil.getValue(request, CURRENT_ENV);
		if (currentEnvCookie!=null && currentEnvCookie.trim().length()>0) {
			for (XxlConfEnvEntity envItem: envList) {
				if (currentEnvCookie.equals(envItem.getEnv())) {
					currentEnv = envItem.getEnv();
				}
			}
		}

		request.setAttribute("envList", envList);
		request.setAttribute(CURRENT_ENV, currentEnv);

		return super.preHandle(request, response, handler);
	}
	
}
