package com.kiwa.booksys2.base;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kiwa.booksys2.service.IPayment;

@Service
public class PaymentFactory {
	@Autowired
	private Map<String, IPayment> strategyMap; // Spring会自动注入所有实现了PaymentType接口的类，这样，在下面就可以使用get方法得到其下的子类了

	public IPayment getStrategy(String channelCode) {
		// 1. 将字符串 code 转为枚举
		PayChannelEnum channel = PayChannelEnum.getByCode(channelCode);

		// 2. 从 Map 中根据枚举定义的 beanName 拿到具体的实现类
		IPayment strategy = strategyMap.get(channel.getBeanName());

		if (strategy == null) {
			throw new RuntimeException("支付策略未配置: " + channelCode);
		}
		return strategy;
	}
}
