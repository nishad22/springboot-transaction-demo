package net.transaction.springboot_transaction_demo.repository;

import net.transaction.springboot_transaction_demo.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
