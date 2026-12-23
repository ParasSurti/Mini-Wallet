package com.paras.miniWallet.repository;

import com.paras.miniWallet.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long>
{
}
