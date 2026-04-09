package com.assesment.springboot_rhb.repository;

import com.assesment.springboot_rhb.entity.Account;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    @Query("SELECT a FROM Account a JOIN a.customer c WHERE c.name = :name")
    Page<Account> findAccountsByCustomerName(String name, Pageable pageable);
}
