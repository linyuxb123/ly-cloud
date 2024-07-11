package top.linyuxb.lycloud.admin.service.impl;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import top.linyuxb.lycloud.admin.core.util.CookieUtil;
import top.linyuxb.lycloud.admin.core.util.JacksonUtil;
import top.linyuxb.lycloud.admin.core.util.ReturnT;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.DigestUtils;
import top.linyuxb.lycloud.admin.entity.XxlConfUserEntity;
import top.linyuxb.lycloud.admin.repository.XxlConfUserRepository;

import java.math.BigInteger;

/**
 * Login Service
 *
 * @author xuxueli 2018-02-04 03:25:55
 */
@Configuration
public class LoginService {

    public static final String LOGIN_IDENTITY = "LY_CLOUD_LOGIN_IDENTITY";

    @Resource
    private XxlConfUserRepository xxlConfUserRepository;

    private String makeToken(XxlConfUserEntity xxlConfUser){
        String tokenJson = JacksonUtil.writeValueAsString(xxlConfUser);
        String tokenHex = new BigInteger(tokenJson.getBytes()).toString(16);
        return tokenHex;
    }
    private XxlConfUserEntity parseToken(String tokenHex){
        XxlConfUserEntity xxlConfUser = null;
        if (tokenHex != null) {
            String tokenJson = new String(new BigInteger(tokenHex, 16).toByteArray());      // username_password(md5)
            xxlConfUser = JacksonUtil.readValue(tokenJson, XxlConfUserEntity.class);
        }
        return xxlConfUser;
    }

    /**
     * login
     *
     * @param response
     * @param usernameParam
     * @param passwordParam
     * @param ifRemember
     * @return
     */
    public ReturnT<String> login(HttpServletResponse response, String usernameParam, String passwordParam, boolean ifRemember){

        XxlConfUserEntity xxlConfUser = xxlConfUserRepository.findByUsername(usernameParam);
        if (xxlConfUser == null) {
            return new ReturnT<String>(500, "账号或密码错误");
        }

        String passwordParamMd5 = DigestUtils.md5DigestAsHex(passwordParam.getBytes());
        if (!xxlConfUser.getPassword().equals(passwordParamMd5)) {
            return new ReturnT<String>(500, "账号或密码错误");
        }

        String loginToken = makeToken(xxlConfUser);

        // do login
        CookieUtil.set(response, LOGIN_IDENTITY, loginToken, ifRemember);
        return ReturnT.SUCCESS;
    }

    /**
     * logout
     *
     * @param request
     * @param response
     */
    public void logout(HttpServletRequest request, HttpServletResponse response){
        CookieUtil.remove(request, response, LOGIN_IDENTITY);
    }

    /**
     * logout
     *
     * @param request
     * @return
     */
    public XxlConfUserEntity ifLogin(HttpServletRequest request){
        String cookieToken = CookieUtil.getValue(request, LOGIN_IDENTITY);
        if (cookieToken != null) {
            XxlConfUserEntity cookieUser = parseToken(cookieToken);
            if (cookieUser != null) {
                XxlConfUserEntity dbUser = xxlConfUserRepository.findByUsername(cookieUser.getUsername());
                if (dbUser != null) {
                    if (cookieUser.getPassword().equals(dbUser.getPassword())) {
                        return dbUser;
                    }
                }
            }
        }
        return null;
    }

}
