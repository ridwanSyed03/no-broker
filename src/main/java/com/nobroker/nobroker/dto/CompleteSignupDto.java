package com.nobroker.nobroker.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompleteSignupDto {

    private String email;
    private String username;
    private String phoneNo;
}