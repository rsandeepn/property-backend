package com.propertymithra.propertymithra_api.lead.repository;

import com.propertymithra.propertymithra_api.lead.entity.OtpTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OtpTransactionRepository extends JpaRepository<OtpTransaction, Long> {

    Optional<OtpTransaction> findByReferenceId(String referenceId);
}
