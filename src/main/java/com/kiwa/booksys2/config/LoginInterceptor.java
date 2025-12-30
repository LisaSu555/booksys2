package com.kiwa.booksys2.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.kiwa.booksys2.utils.JwtUtils;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class LoginInterceptor implements HandlerInterceptor {

	@Autowired
	private JwtUtils jwtUtils;

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		// 1. 放行 OPTIONS 请求
		if ("OPTIONS".equals(request.getMethod())) {
			return true;
		}

		// 2. 获取 token
		String token = request.getHeader("token");

		if (token != null && !token.isEmpty()) {
			try {
				// 3. 使用 java-jwt 的解析方式
				DecodedJWT decodedJWT = jwtUtils.parseToken(token);

				// 从 Token 中提取 userId 并存入 request 作用域
				Long userId = decodedJWT.getClaim("userId").asLong();
				request.setAttribute("userId", userId);

				return true; // 校验成功，放行
			} catch (Exception e) {
				System.err.println("Token 验证失败: " + e.getMessage());
			}
		}

		// 4. 校验失败：设置状态码为 401，并拦截请求
		response.setStatus(401);
		// 可选：设置返回内容类型为 JSON，方便前端读取
		response.setContentType("application/json;charset=utf-8");
		response.getWriter().write("{\"code\":401, \"msg\":\"请先登录\"}");
		return false;
	}
}