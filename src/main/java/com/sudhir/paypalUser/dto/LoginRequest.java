package com.sudhir.paypalUser.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class LoginRequest {

    private String email;
    private String password;
}
