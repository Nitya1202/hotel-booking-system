package com.hotel.hotelbooking.repository;

import com.hotel.hotelbooking.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

}