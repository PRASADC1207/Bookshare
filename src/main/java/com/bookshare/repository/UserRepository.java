package com.bookshare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookshare.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

}