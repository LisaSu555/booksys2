package com.kiwa.booksys2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kiwa.booksys2.base.PaymentFactory;
import com.kiwa.booksys2.base.ResultMsg;
import com.kiwa.booksys2.domain.vi.OrderPayRequest;
import com.kiwa.booksys2.service.IPayment;

@RestController
@RequestMapping("/api/pay")
public class PaymentController {

	@Autowired
	private PaymentFactory paymentFactory;

	@PostMapping("/submit")
	public ResultMsg<String> doPay(@RequestBody OrderPayRequest request) {
		// 1. 根据前端传来的支付类型（比如微信），获取对应的策略实现
		IPayment strategy = paymentFactory.getStrategy(request.getPayChannel());

		// 2. 直接调用接口方法，不需要知道它是微信还是支付宝
		String payMsg = strategy.BillPay(request);
		ResultMsg<String> result = ResultMsg.success(payMsg, null);
		return result;
	}
}
