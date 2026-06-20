package com.sg_pharma.ticketing_platform.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TicketResponseDTO {
    private Long id;

    private String ticketNumber;

    private String title;

    private String description;

    private String status;

    private String employeeName;

    private String managerName;

    private String departmentName;
}
