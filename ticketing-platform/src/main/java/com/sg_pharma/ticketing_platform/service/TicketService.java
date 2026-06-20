package com.sg_pharma.ticketing_platform.service;

import com.sg_pharma.ticketing_platform.dto.CreateTicketDTO;
import com.sg_pharma.ticketing_platform.entity.Department;
import com.sg_pharma.ticketing_platform.entity.Ticket;
import com.sg_pharma.ticketing_platform.entity.User;
import com.sg_pharma.ticketing_platform.entity.enums.TicketStatus;
import com.sg_pharma.ticketing_platform.repository.DepartmentRepository;
import com.sg_pharma.ticketing_platform.repository.TicketRepository;
import com.sg_pharma.ticketing_platform.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final TicketRepository ticketRepository;
    private final DepartmentRepository departmentRepository;
    private final UserRepository userRepository;

    private final EmailService emailService;

    public Ticket createTicket(
            CreateTicketDTO dto,
            Long employeeId
    ) {

        User employee = userRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Department department =
                departmentRepository.findById(dto.getDepartmentId())
                        .orElseThrow(() -> new RuntimeException("Department not found"));

        Ticket ticket = Ticket.builder()
                .ticketNumber(
                        "TKT-" +
                                UUID.randomUUID()
                                        .toString()
                                        .substring(0,8)
                )
                .title(dto.getTitle())
                .description(dto.getDescription())
                .department(department)
                .employee(employee)
                .assignedManager(department.getManager())
                .status(TicketStatus.OPEN)
                .createdAt(LocalDateTime.now())
                .build();

//        emailService.sendEmail(
//                department.getManager().getEmail(),
//                "New Ticket Created",
//                "A new ticket has been assigned to you."
//        );
        return ticketRepository.save(ticket);

    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    public Ticket getTicket(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Ticket not found"));
    }

    public Ticket updateStatus(
            Long ticketId,
            TicketStatus status
    ) {

        Ticket ticket =
                ticketRepository.findById(ticketId)
                        .orElseThrow(() ->
                                new RuntimeException("Ticket not found"));

        ticket.setStatus(status);

        if(status == TicketStatus.RESOLVED){

            ticket.setResolvedAt(LocalDateTime.now());

//            emailService.sendEmail(
//                    ticket.getEmployee().getEmail(),
//                    "Ticket Resolved",
//                    "Your ticket has been resolved."
//            );
        }

        if(status == TicketStatus.CLOSED){
            ticket.setClosedAt(LocalDateTime.now());
        }

        return ticketRepository.save(ticket);
    }
}
