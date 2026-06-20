package com.sg_pharma.ticketing_platform.repository;

import com.sg_pharma.ticketing_platform.entity.Comment;
import com.sg_pharma.ticketing_platform.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByTicket(Ticket ticket);

}