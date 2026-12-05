package pl.wsb.hotelbook.payment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.hotelbook.payment.entity.Payment;

import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByRefunded(Boolean refunded);
}

