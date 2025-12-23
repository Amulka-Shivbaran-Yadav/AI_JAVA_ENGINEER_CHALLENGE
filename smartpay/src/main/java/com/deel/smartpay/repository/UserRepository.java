package com.deel.smartpay.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deel.smartpay.entity.User;

public interface UserRepository extends JpaRepository<User,Long>  {

}
