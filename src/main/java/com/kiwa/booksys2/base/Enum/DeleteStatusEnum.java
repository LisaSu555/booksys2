package com.kiwa.booksys2.base.Enum;

import com.baomidou.mybatisplus.annotation.EnumValue;

// 删除的枚举
public enum DeleteStatusEnum {
	// 定义枚举实例
	NOT_DELETED(0, "未删除"), DELETED(1, "已删除");

	// 关键：@EnumValue 告诉 MyBatis-Plus 存取这个 code 字段
	@EnumValue
	private final int code;
	private final String desc;

	// 构造函数
	DeleteStatusEnum(int code, String desc) {
		this.code = code;
		this.desc = desc;
	}

	// 手动编写 Getter 方法
	public int getCode() {
		return code;
	}

	public String getDesc() {
		return desc;
	}
}
