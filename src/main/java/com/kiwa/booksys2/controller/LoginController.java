package com.kiwa.booksys2.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kiwa.booksys2.base.ResultMsg;
import com.kiwa.booksys2.base.Enum.ExecuteResult;
import com.kiwa.booksys2.domain.User;
import com.kiwa.booksys2.domain.vi.LoginDTO;
import com.kiwa.booksys2.service.IUserService;
import com.kiwa.booksys2.utils.JwtUtils;

@RestController
@RequestMapping("/auth")
public class LoginController {

	@Autowired
	private IUserService userService;
	@Autowired
	private JwtUtils jwtUtils;

	@PostMapping("/login")
	public ResultMsg login(@RequestBody LoginDTO loginDTO) {
		// 1. 验证用户是否存在
		User user = userService.getOne(new LambdaQueryWrapper<User>().eq(User::getUsername, loginDTO.getUsername()));

		if (user == null) {
			return ResultMsg.error(0, "账号或密码错误"); // 提示模糊一点更安全
		}

		// 2. 验证密码 (建议后续改为 BCryptPasswordEncoder 加密对比)
		if (!user.getPassword().equals(loginDTO.getPassword())) {
			return ResultMsg.error(0, "账号或密码错误");
		}

		// 3. 生成 Token
		String token = jwtUtils.createToken(user.getId(), user.getUsername());

		// 4. 封装返回结果
		Map<String, Object> result = new HashMap<>();
		result.put("token", token);
		result.put("user", user); // 包含昵称、头像等信息

		return ResultMsg.success(ExecuteResult.SUCCESS.getMessage(), result);
	}
}
