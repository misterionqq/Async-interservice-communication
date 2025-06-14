package edu.hse.payments.repository;

import edu.hse.payments.entity.InboxEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface InboxEventRepository extends JpaRepository<InboxEvent, UUID> {}
