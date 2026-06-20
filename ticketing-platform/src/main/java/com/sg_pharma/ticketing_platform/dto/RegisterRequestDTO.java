package com.sg_pharma.ticketing_platform.dto;

import com.sg_pharma.ticketing_platform.entity.enums.Role;
import lombok.Data;

@Data
public class RegisterRequestDTO {

    private String name;
    private String email;
    private String password;
    private Role role;

}