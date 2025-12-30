package com.kiwa.booksys2.utils;

import java.util.Date;

import org.springframework.stereotype.Component;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;

@Component
public class JwtUtils {
	// 秘钥
	private static final String SECRET = "my_secret_key_123456";
	// 过期时间：24小时
	private static final long EXPIRE = 60 * 60 * 24 * 1000;

	/**
	 * 生成 Token
	 */
	public String createToken(Long userId, String username) {
		Date now = new Date();
		Date expiration = new Date(now.getTime() + EXPIRE);

		return JWT.create().withHeader(java.util.Map.of("typ", "JWT", "alg", "HS256")).withSubject(username)
				.withClaim("userId", userId) // 存入用户ID
				.withIssuedAt(now) // 签发时间
				.withExpiresAt(expiration) // 过期时间
				.sign(Algorithm.HMAC256(SECRET)); // 签名加密
	}

	/**
	 * 解析并验证 Token
	 */
	public DecodedJWT parseToken(String token) {
		Algorithm algorithm = Algorithm.HMAC256(SECRET);
		JWTVerifier verifier = JWT.require(algorithm).build();
		// 如果 token 无效或过期，这里会抛出异常
		return verifier.verify(token);
	}
}