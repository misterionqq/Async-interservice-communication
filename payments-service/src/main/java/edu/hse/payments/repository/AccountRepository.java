package edu.hse.payments.repository;

import edu.hse.payments.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface AccountRepository extends JpaRepository<Account, UUID> {
    Optional<Account> findByUserId(long userId);
    boolean existsByUserId(long userId);
}