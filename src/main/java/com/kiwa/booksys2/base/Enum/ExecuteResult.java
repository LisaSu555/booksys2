package com.kiwa.booksys2.base.Enum;

public enum ExecuteResult {
	SUCCESS(0, "执行成功"), ERROR(1, "执行失败"), DUPLICATENAME(11, "执行失败，名称重复"), LOSTID(12, "执行失败，数据对象没有id"),
	DATAISNULL(13, "数据不存在，执行失败");

	private final int code;
	private final String message;

	ExecuteResult(int code, String message) {
		this.code = code;
		this.message = message;
	}

	public int getCode() {
		return code;
	}

	public String getMessage() {
		return message;
	}
}
