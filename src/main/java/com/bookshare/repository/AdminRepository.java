package com.bookshare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookshare.model.Admin;

public interface AdminRepository extends JpaRepository<Admin, Long> {

}