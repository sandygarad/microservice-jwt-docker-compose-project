package com.payment.payment_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.payment.payment_service.config.OrderConfig;
import com.payment.payment_service.dto.OrderDetails;


@FeignClient(name = "order-service", url = "${order.service.url}", path = "/ecomapi/order", configuration = OrderConfig.class)
public interface OrderFeignClient {

	@GetMapping("/orderDetails/{orderNumber}")
	public OrderDetails getOrderDetails(@PathVariable String orderNumber);
}
