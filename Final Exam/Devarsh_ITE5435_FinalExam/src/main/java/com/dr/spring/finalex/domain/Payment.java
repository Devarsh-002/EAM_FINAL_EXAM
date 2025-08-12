package com.dr.spring.finalex.domain;

import java.time.LocalDate;
import jakarta.validation.constraints.*;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class Payment {
@NotBlank private String method;
@Positive @NotNull private Double amount;
@NotBlank private String status;
private LocalDate date;
}