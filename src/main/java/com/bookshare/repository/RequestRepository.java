package com.bookshare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookshare.model.Request;

public interface RequestRepository extends JpaRepository<Request, Long> {

}