package com.sg_pharma.ticketing_platform.dto;

import lombok.Data;

@Data
public class CreateTicketDTO {

    private String title;

    private String description;

    private Long departmentId;

}