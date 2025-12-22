package com.alpha.DemoRideWave.Ripositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.DemoRideWave.Entities.Payment;
@Repository
public interface PaymentRepo extends JpaRepository<Payment, Integer>{

}
