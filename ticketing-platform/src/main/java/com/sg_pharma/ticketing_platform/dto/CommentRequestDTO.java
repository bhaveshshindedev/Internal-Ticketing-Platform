package com.sg_pharma.ticketing_platform.dto;

import lombok.Data;

@Data
public class CommentRequestDTO {

    private Long ticketId;

    private String message;

}