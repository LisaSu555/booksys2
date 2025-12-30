package com.kiwa.booksys2.service.Impl;

import org.springframework.stereotype.Service;

import com.kiwa.booksys2.domain.vi.OrderPayRequest;
import com.kiwa.booksys2.service.IPayment;

@Service("wechatPayServiceImpl")
public class WechatPaymentImpl implements IPayment {
	@Override
	public String BillPay(OrderPayRequest request) {

		return "调用了微信的支付api";
	}

	@Override
	public String ResfullPay(String id) {
		return null;
	}
}