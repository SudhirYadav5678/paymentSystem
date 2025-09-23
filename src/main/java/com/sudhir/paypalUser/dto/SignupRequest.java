package com.sudhir.paypalUser.dto;

import lombok.*;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SignupRequest {

    private String name;
    private String email;
    private String password;
    private String adminKey;
}
