package com.helpdesk.ticket.infrastructure.persistence.repository;

import com.helpdesk.ticket.infrastructure.persistence.entity.TicketEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaTicketRepository extends JpaRepository<TicketEntity, UUID> {
}
