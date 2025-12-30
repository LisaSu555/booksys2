package com.kiwa.booksys2.domain.vi;

import java.math.BigDecimal;
import java.util.Map;

public class OrderPayRequest {

	/**
	 * 1. 路由关键字段：支付渠道编码 前端传入值如："ALIPAY", "WXPAY" 对应我们之前枚举类 PayChannelEnum 中的 code
	 */
	private String payChannel;

	/**
	 * 2. 业务核心字段
	 */
	private String orderId; // 订单号
	private BigDecimal amount; // 支付金额
	private String subject; // 商品名称/描述

	/**
	 * 3. 身份识别字段 (可选)
	 */
	private String userId; // 用户的唯一 ID

	/**
	 * 4. 扩展字段：容纳不同渠道的差异化参数 例如：微信支付可能需要前端传 openId 支付宝可能需要传 returnUrl
	 */
	private Map<String, Object> extraParams;

	public String getPayChannel() {
		return payChannel;
	}

	public void setPayChannel(String payChannel) {
		this.payChannel = payChannel;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public Map<String, Object> getExtraParams() {
		return extraParams;
	}

	public void setExtraParams(Map<String, Object> extraParams) {
		this.extraParams = extraParams;
	}

}