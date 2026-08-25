package com.example.demo.request;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateMemberRequest {

    @NotBlank(message = "Member name is required.!")
    private String name;

    @NotBlank(message = "Email is required.!")
    @Email(message = "Please provide a valid email address.!")
    private String email;

    @NotBlank(message = "Phone number is required.!")
    private String phoneNumber;

    @NotBlank(message = "Membership date is required.!")
    private String memberShipDate;

    @NotBlank(message = "Expiry date is required.!")
    private String expiryDate;

    private LocalDateTime membersJoinedDate;

    private LocalDateTime renevalDate;
}