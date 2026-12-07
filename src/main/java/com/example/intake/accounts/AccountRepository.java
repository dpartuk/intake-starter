package com.example.intake.accounts;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** Access to {@link Account}s. */
public interface AccountRepository extends JpaRepository<Account, Long> {

  Optional<Account> findByTenantIdAndExternalId(String tenantId, String externalId);

  long countByTenantId(String tenantId);
}
