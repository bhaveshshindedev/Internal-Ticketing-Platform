package com.sg_pharma.ticketing_platform.dto;

import com.sg_pharma.ticketing_platform.entity.enums.TicketStatus;
import lombok.Data;

@Data
public class TicketStatusUpdateDTO {

    private TicketStatus status;

}