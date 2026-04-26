package com.byld.portfolio_api.repository;

import com.byld.portfolio_api.entity.Sip;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SipRepository extends JpaRepository<Sip, UUID> {
}