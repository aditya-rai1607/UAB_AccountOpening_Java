package com.newgen.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.newgen.model.UserAllDetails;

public interface AccountRepository extends JpaRepository<UserAllDetails, Long> {

}
