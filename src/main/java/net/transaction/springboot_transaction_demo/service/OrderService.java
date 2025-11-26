package net.transaction.springboot_transaction_demo.service;

import net.transaction.springboot_transaction_demo.dto.OrderRequest;
import net.transaction.springboot_transaction_demo.dto.OrderResponse;

public interface OrderService {

    OrderResponse placeOrder(OrderRequest orderRequest);
}