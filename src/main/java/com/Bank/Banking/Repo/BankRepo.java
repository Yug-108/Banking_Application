package com.Bank.Banking.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Bank.Banking.Entity.Account;
@Repository
public interface BankRepo extends JpaRepository<Account,Long>{

}
