package com.sg_pharma.ticketing_platform.service;

import com.sg_pharma.ticketing_platform.dto.CommentRequestDTO;
import com.sg_pharma.ticketing_platform.entity.Comment;
import com.sg_pharma.ticketing_platform.entity.Ticket;
import com.sg_pharma.ticketing_platform.entity.User;
import com.sg_pharma.ticketing_platform.repository.CommentRepository;
import com.sg_pharma.ticketing_platform.repository.TicketRepository;
import com.sg_pharma.ticketing_platform.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;

    public Comment addComment(
            CommentRequestDTO dto,
            Long userId
    ) {

        Ticket ticket =
                ticketRepository.findById(dto.getTicketId())
                        .orElseThrow(() ->
                                new RuntimeException("Ticket not found"));

        User user =
                userRepository.findById(userId)
                        .orElseThrow(() ->
                                new RuntimeException("User not found"));

        Comment comment =
                Comment.builder()
                        .ticket(ticket)
                        .user(user)
                        .message(dto.getMessage())
                        .build();

        return commentRepository.save(comment);
    }

    public List<Comment> getComments(
            Long ticketId
    ) {

        Ticket ticket =
                ticketRepository.findById(ticketId)
                        .orElseThrow(() ->
                                new RuntimeException("Ticket not found"));

        return commentRepository.findByTicket(ticket);
    }
}
