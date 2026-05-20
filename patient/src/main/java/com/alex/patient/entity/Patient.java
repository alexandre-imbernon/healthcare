package com.alex.patient.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Patient {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "First name cannot be blank")
    private String firstName;
    @NotBlank(message = "Last name cannot be blank")
    private String lastName;
    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Invalid email format")
    @Column(unique = true)
    private String email;
    @NotBlank(message = "Phone number cannot be blank")
    @Pattern(regexp = "^[0-9]{10}$", message = "Invalid phone number format" )
    private String phoneNumber;
    @NotBlank(message = "Address cannot be blank")
    private String address;
    @NotBlank(message = "Gender cannot be blank")
    private String gender;
    @NotNull(message = "Birth date cannot be null")
    @Past(message = "Birth date cannot be in the future")
    private LocalDate birthDate;

}
