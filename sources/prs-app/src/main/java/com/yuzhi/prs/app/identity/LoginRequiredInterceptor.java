package com.yuzhi.prs.app.identity;

import com.yuzhi.prs.common.security.UserContextHolder;
import com.yuzhi.prs.common.web.BizException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

/** /api/** 默认要求登录；身份头由边缘 forwardAuth 注入。 */
class LoginRequiredInterceptor implements HandlerInterceptor {

  @Override
  public boolean preHandle(HttpServletRequest request, HttpServletResponse response,
      Object handler) {
    if (UserContextHolder.get() == null) {
      throw new BizException(401, "未登录");
    }
    return true;
  }
}
