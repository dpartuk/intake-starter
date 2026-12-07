package com.example.intake.accounts;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.intake.support.PostgresTestBase;
import java.time.Instant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class AccountRepositoryTest extends PostgresTestBase {

  @Autowired private AccountRepository repository;

  @Test
  void findsAccountsByTenantAndExternalId() {
    Account account = new Account("tenant-a", "EXT-1");
    account.setName("Acme");
    account.setUpdatedAt(Instant.parse("2026-12-01T00:00:00Z"));
    repository.saveAndFlush(account);

    assertThat(repository.findByTenantIdAndExternalId("tenant-a", "EXT-1")).isPresent();
    assertThat(repository.findByTenantIdAndExternalId("tenant-b", "EXT-1")).isEmpty();
  }
}
