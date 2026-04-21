package com.propertymithra.propertymithra_api.agent.repository;

import com.propertymithra.propertymithra_api.agent.entity.Agent;
import com.propertymithra.propertymithra_api.common.enums.AgentKycStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface AgentRepository extends JpaRepository<Agent, Long> {

    Optional<Agent> findByPhone(String phone);

    Optional<Agent> findByEmail(String email);

    boolean existsByPhone(String phone);

    boolean existsByEmail(String email);

    List<Agent> findByKycStatus(AgentKycStatus kycStatus);

    List<Agent> findByApprovedFalse();

    long countByApprovedFalse();

    long countByApprovedTrue();
    List<Agent> findByApprovedFalseOrderByCreatedAtDesc(Pageable pageable);
}
