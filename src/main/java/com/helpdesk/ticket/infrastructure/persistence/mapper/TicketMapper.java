package com.helpdesk.ticket.infrastructure.persistence.mapper;

import com.helpdesk.ticket.domain.Ticket;
import com.helpdesk.ticket.domain.vo.TicketDescription;
import com.helpdesk.ticket.domain.vo.TicketId;
import com.helpdesk.ticket.domain.vo.TicketTitle;
import com.helpdesk.ticket.infrastructure.persistence.entity.TicketEntity;
import org.springframework.stereotype.Component;

@Component
public class TicketMapper {

    public TicketEntity toEntity(Ticket domain) {
        if (domain == null) return null;

        TicketEntity entity = new TicketEntity();
        entity.setId(domain.getId().id());
        entity.setTitle(domain.getTitle().title());
        entity.setDescription(domain.getDescription().description());
        entity.setStatus(domain.getStatus());
        return entity;
    }

    public Ticket toDomain(TicketEntity entity) {
        if (entity == null) return null;

        return Ticket.restore(
                new TicketId(entity.getId()),
                new TicketTitle(entity.getTitle()),
                new TicketDescription(entity.getDescription()),
                entity.getStatus(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public void updateEntity(Ticket source, TicketEntity target) {
        if (source.getTitle() != null) target.setTitle(source.getTitle().title());
        if (source.getDescription() != null) target.setDescription(source.getDescription().description());
        if (source.getStatus() != null) target.setStatus(source.getStatus());
    }
}
