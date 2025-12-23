package com.deel.smartpay.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deel.smartpay.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction,Long> {

}
