package com.kiwa.booksys2.base;

public enum PayChannelEnum {
	// 定义实例：Code, 描述, 对应Spring中的Bean名称
	ALIPAY("ALIPAY", "支付宝支付", "alipayServiceImpl"), WXPAY("WXPAY", "微信支付", "wechatPayServiceImpl"),
	UNIONPAY("UNIONPAY", "银联支付", "unionPayServiceImpl");

	private final String code;
	private final String description;
	private final String beanName; // 核心：映射到具体的接口实现类名

	PayChannelEnum(String code, String description, String beanName) {
		this.code = code;
		this.description = description;
		this.beanName = beanName;
	}

	// 根据 Code 获取对应的枚举（用于 Controller 接收到的参数转换）
	public static PayChannelEnum getByCode(String code) {
		for (PayChannelEnum channel : values()) {
			if (channel.getCode().equalsIgnoreCase(code)) {
				return channel;
			}
		}
		throw new IllegalArgumentException("未知的支付渠道: " + code);
	}

	// Getter 方法
	public String getCode() {
		return code;
	}

	public String getDescription() {
		return description;
	}

	public String getBeanName() {
		return beanName;
	}
}
