package com.dr.spring.finalex.domain;

import jakarta.validation.constraints.*;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class Customer {
@NotBlank private String firstName;
@NotBlank private String lastName;
@Email @NotBlank private String email;
@Pattern(regexp="\\+?[0-9\\- ]{7,15}") @NotBlank private String phone;
}

