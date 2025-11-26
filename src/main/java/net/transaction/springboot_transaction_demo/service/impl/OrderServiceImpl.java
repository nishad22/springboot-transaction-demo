package net.transaction.springboot_transaction_demo.service.impl;

import net.transaction.springboot_transaction_demo.dto.OrderRequest;
import net.transaction.springboot_transaction_demo.dto.OrderResponse;
import net.transaction.springboot_transaction_demo.entity.Order;
import net.transaction.springboot_transaction_demo.entity.Payment;
import net.transaction.springboot_transaction_demo.exception.PaymentException;
import net.transaction.springboot_transaction_demo.repository.OrderRepository;
import net.transaction.springboot_transaction_demo.repository.PaymentRepository;
import net.transaction.springboot_transaction_demo.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderService {

    private OrderRepository orderRepository;
    private PaymentRepository paymentRepository;

    public OrderServiceImpl(OrderRepository orderRepository, PaymentRepository paymentRepository) {
        this.orderRepository = orderRepository;
        this.paymentRepository = paymentRepository;
    }

    /**
     * problem with below method is that once order is saved, and we get payment exception occurs then
     * payment information won't be saved
     *
     * Solution: @Transactional annotation can be used os that if failure occurs then order will be rollback
     */
    @Override
    @Transactional(rollbackFor = PaymentException.class)
    public OrderResponse placeOrder(OrderRequest orderRequest) {

        Order order = orderRequest.getOrder();
        order.setStatus("INPROGRESS");
        order.setOrderTrackingNumber(UUID.randomUUID().toString());
        orderRepository.save(order);

        Payment payment = orderRequest.getPayment();
        if (!payment.getType().equalsIgnoreCase("DEBIT")){
            throw new PaymentException("Payment card type do not support");
        }
        payment.setOrderId(order.getId());
        paymentRepository.save(payment);

        OrderResponse orderResponse = new OrderResponse();
        orderResponse.setOrderTrackingNumber(order.getOrderTrackingNumber());
        orderResponse.setStatus(order.getStatus());
        orderResponse.setMessage("SUCCESS");
        return orderResponse;
    }
}
