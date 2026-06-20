package com.sg_pharma.ticketing_platform.repository;

import com.sg_pharma.ticketing_platform.entity.Ticket;
import com.sg_pharma.ticketing_platform.entity.User;
import com.sg_pharma.ticketing_platform.entity.enums.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findByEmployee(User employee);

    List<Ticket> findByAssignedManager(User manager);

    List<Ticket> findByStatus(TicketStatus status);

}