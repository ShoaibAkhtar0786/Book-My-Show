package org.cfs.bms.repository;

import org.cfs.bms.model.Booking;
import org.cfs.bms.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment,Long> {

    Optional<Payment> findByTransactionId(String transactionId);


}
