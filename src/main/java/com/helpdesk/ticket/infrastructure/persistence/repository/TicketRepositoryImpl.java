package com.helpdesk.ticket.infrastructure.persistence.repository;

import com.helpdesk.ticket.domain.Ticket;
import com.helpdesk.ticket.domain.TicketRepository;
import com.helpdesk.shared.ResourceNotFoundException;
import com.helpdesk.ticket.infrastructure.persistence.entity.TicketEntity;
import com.helpdesk.ticket.infrastructure.persistence.mapper.TicketMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class TicketRepositoryImpl implements TicketRepository {

    private final JpaTicketRepository repository;
    private final TicketMapper mapper;

    @Override
    public Ticket save(Ticket ticket) {
        TicketEntity entity = mapper.toEntity(ticket);
        return mapper.toDomain(repository.save(entity));
    }

    @Override
    public List<Ticket> findAll() {
        return repository.findAll()
                .stream().map(mapper::toDomain).toList();
    }

    @Override
    public Ticket findById(String id) {
        return repository.findById(UUID.fromString(id))
                .map(mapper::toDomain)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found. ID: " + id));
    }

    @Override
    public Ticket update(Ticket ticket, String id) {
        return repository.findById(UUID.fromString(id))
                .map(entity -> {
                    mapper.updateEntity(ticket, entity);
                    return repository.save(entity);
                })
                .map(mapper::toDomain)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found. ID: " + id));
    }

    @Override
    public void deleteById(String id) {
        UUID ticketId = UUID.fromString(id);

        if (!repository.existsById(ticketId)) {
            throw new ResourceNotFoundException("Ticket not found. ID: " + id);
        }
        repository.deleteById(ticketId);
    }
}
