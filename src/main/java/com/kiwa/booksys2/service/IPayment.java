package com.kiwa.booksys2.service;

import com.kiwa.booksys2.domain.vi.OrderPayRequest;

public interface IPayment {
	// 执行支付
	String BillPay(OrderPayRequest request);

	// 执行退款
	String ResfullPay(String orderId);
}
