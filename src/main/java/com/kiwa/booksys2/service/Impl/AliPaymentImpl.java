package com.kiwa.booksys2.service.Impl;

import org.springframework.stereotype.Service;

import com.kiwa.booksys2.domain.vi.OrderPayRequest;
import com.kiwa.booksys2.service.IPayment;

@Service("alipayServiceImpl")
public class AliPaymentImpl implements IPayment {

	@Override
	public String BillPay(OrderPayRequest request) {
		// TODO Auto-generated method stub
		return "调用了阿里支付api";
	}

	@Override
	public String ResfullPay(String orderId) {
		// TODO Auto-generated method stub
		return "";
	}

}
