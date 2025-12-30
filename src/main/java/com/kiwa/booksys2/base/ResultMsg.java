package com.kiwa.booksys2.base;

public class ResultMsg<T> {
	/**
	 * 业务状态码 (注意：这不同于 HTTP 状态码) 例如：200 表示成功，500 表示服务器错误，4001 表示支付余额不足
	 */
	private int code;

	/**
	 * 响应消息 成功时通常为 "操作成功"，失败时为具体的错误描述
	 */
	private String message;

	/**
	 * 实际返回的数据 使用泛型 T，可以承载任何对象（如 PayResponse, UserInfo 等）
	 */
	private T data;

	/**
	 * 时间戳
	 */
	private long timestamp;

	// --- 快速构造静态方法 ---

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

	public long getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(long timestamp) {
		this.timestamp = timestamp;
	}

//	// 成功返回
//	public static <T> ResultMsg<T> success(T data) {
//		ResultMsg<T> result = new ResultMsg<>();
//		result.setCode(200);
//		result.setMessage("success");
//		result.setData(data);
//		result.setTimestamp(System.currentTimeMillis());
//		return result;
//	}
//
//	// 成功返回
//	public static <T> ResultMsg<T> success(int code, String msg) {
//		ResultMsg<T> result = new ResultMsg<>();
//		result.setCode(200);
//		result.setMessage(msg);
//		result.setTimestamp(System.currentTimeMillis());
//		return result;
//	}

	// 成功返回(带消息)
	public static <T> ResultMsg<T> success(String msg, T data) {
		ResultMsg<T> result = new ResultMsg<>();
		result.setCode(200);
		result.setMessage(msg);
		result.setData(data);
		result.setTimestamp(System.currentTimeMillis());
		return result;
	}

	// 失败返回
	public static <T> ResultMsg<T> error(int code, String message) {
		ResultMsg<T> result = new ResultMsg<>();
		result.setCode(code);
		result.setMessage(message);
		result.setTimestamp(System.currentTimeMillis());
		return result;
	}
}