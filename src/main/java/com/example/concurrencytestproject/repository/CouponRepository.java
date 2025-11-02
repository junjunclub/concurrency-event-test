package com.example.concurrencytestproject.repository;

import com.example.concurrencytestproject.domain.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CouponRepository extends JpaRepository<Coupon, Long> {
}
