package com.sg_pharma.ticketing_platform.controller;

import com.sg_pharma.ticketing_platform.dto.CommentRequestDTO;
import com.sg_pharma.ticketing_platform.entity.Comment;
import com.sg_pharma.ticketing_platform.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    @PostMapping("/{userId}")
    public Comment addComment(
            @RequestBody CommentRequestDTO dto,
            @PathVariable Long userId
    ) {

        return commentService.addComment(
                dto,
                userId
        );
    }

    @GetMapping("/{ticketId}")
    public List<Comment> getComments(
            @PathVariable Long ticketId
    ) {

        return commentService.getComments(ticketId);
    }
}
