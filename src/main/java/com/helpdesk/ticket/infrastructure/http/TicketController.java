package com.helpdesk.ticket.infrastructure.http;

import com.helpdesk.ticket.application.*;
import com.helpdesk.ticket.infrastructure.http.request.CreateTicketRequest;
import com.helpdesk.ticket.infrastructure.http.request.UpdateTicketRequest;
import com.helpdesk.ticket.infrastructure.http.response.TicketResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tickets")
public class TicketController {

    private final CreateTicketUseCase createTicketUseCase;
    private final ListAllTicketsUseCase listAllTicketsUseCase;
    private final FindTicketByIdUseCase findTicketByIdUseCase;
    private final UpdateTicketUseCase updateTicketUseCase;
    private final DeleteTicketUseCase deleteTicketUseCase;

    @PostMapping
    public ResponseEntity<TicketResponse> createTicket(@RequestBody CreateTicketRequest ticketRequest) {
        var output = createTicketUseCase.execute(ticketRequest.toInput());
        var response = TicketResponse.from(output);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @GetMapping
    public List<TicketResponse> listAllTickets() {
        return listAllTicketsUseCase.execute()
                .stream()
                .map(TicketResponse::from)
                .toList();
    }

    @GetMapping("/{id}")
    public TicketResponse findTicketById(@PathVariable String id) {
        var output = findTicketByIdUseCase.execute(id);
        return TicketResponse.from(output);
    }

    @PatchMapping("/{id}")
    public TicketResponse updateTicket(@RequestBody UpdateTicketRequest request, @PathVariable String id) {
        var output = updateTicketUseCase.execute(request.toInput(), id);
        return TicketResponse.from(output);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        deleteTicketUseCase.execute(id);
    }
}
