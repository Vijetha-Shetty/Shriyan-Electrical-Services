package org.java.shriyanelectricalservices.repository;

import org.java.shriyanelectricalservices.entity.AdminUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminUserRepository extends JpaRepository<AdminUser,Integer> {
    Optional<AdminUser> findByUsername(String username);
}
