package com.sg_pharma.ticketing_platform.controller;

import com.sg_pharma.ticketing_platform.dto.CreateTicketDTO;
import com.sg_pharma.ticketing_platform.dto.TicketStatusUpdateDTO;
import com.sg_pharma.ticketing_platform.entity.Ticket;
import com.sg_pharma.ticketing_platform.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {
    private final TicketService ticketService;

    @PostMapping("/{employeeId}")
    public Ticket createTicket(
            @RequestBody CreateTicketDTO dto,
            @PathVariable Long employeeId
    ) {

        return ticketService.createTicket(
                dto,
                employeeId
        );
    }

    @GetMapping
    public List<Ticket> getAllTickets() {
        return ticketService.getAllTickets();
    }

    @GetMapping("/{id}")
    public Ticket getTicket(
            @PathVariable Long id
    ) {
        return ticketService.getTicket(id);
    }

    @PutMapping("/{ticketId}/status")
    public Ticket updateStatus(
            @PathVariable Long ticketId,
            @RequestBody TicketStatusUpdateDTO dto
    ) {

        return ticketService.updateStatus(
                ticketId,
                dto.getStatus()
        );
    }
}
