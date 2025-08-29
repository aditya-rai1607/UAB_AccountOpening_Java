package com.newgen.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.newgen.model.UserAllDetails;
import com.newgen.repository.AccountRepository;

@Service
public class AccountCreationLogic {

	@Autowired
	private AccountRepository accountRepository;

	public UserAllDetails getUserData(UserAllDetails useDetails) {
		return accountRepository.save(useDetails);

	}

}
