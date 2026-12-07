package com.example.intake.accounts;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

/** A customer's account (a company in their CRM). {@code externalId} is unique per tenant. */
@Entity
@Table(
    name = "accounts",
    uniqueConstraints =
        @UniqueConstraint(
            name = "uq_accounts_tenant_external_id",
            columnNames = {"tenant_id", "external_id"}))
public class Account {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "tenant_id", nullable = false)
  private String tenantId;

  @Column(name = "external_id", nullable = false)
  private String externalId;

  @Column(name = "name", nullable = false)
  private String name;

  @Column(name = "email")
  private String email;

  @Column(name = "country", length = 2)
  private String country;

  @Column(name = "annual_revenue", precision = 19, scale = 2)
  private BigDecimal annualRevenue;

  @Column(name = "created_at")
  private LocalDate createdAt;

  @Column(name = "updated_at", nullable = false)
  private Instant updatedAt;

  protected Account() {}

  public Account(String tenantId, String externalId) {
    this.tenantId = Objects.requireNonNull(tenantId, "tenantId");
    this.externalId = Objects.requireNonNull(externalId, "externalId");
  }

  public Long getId() {
    return id;
  }

  public String getTenantId() {
    return tenantId;
  }

  public String getExternalId() {
    return externalId;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getCountry() {
    return country;
  }

  public void setCountry(String country) {
    this.country = country;
  }

  public BigDecimal getAnnualRevenue() {
    return annualRevenue;
  }

  public void setAnnualRevenue(BigDecimal annualRevenue) {
    this.annualRevenue = annualRevenue;
  }

  public LocalDate getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(LocalDate createdAt) {
    this.createdAt = createdAt;
  }

  public Instant getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(Instant updatedAt) {
    this.updatedAt = updatedAt;
  }
}
