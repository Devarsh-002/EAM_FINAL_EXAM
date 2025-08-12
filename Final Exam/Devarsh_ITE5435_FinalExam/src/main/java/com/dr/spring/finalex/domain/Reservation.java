package com.dr.spring.finalex.domain;

import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;

@Data                      
@NoArgsConstructor
@AllArgsConstructor
@Document("reservations")
public class Reservation {
  @Id private String id;

  @NotBlank private String flightNumber;
  @NotBlank private String origin;
  @NotBlank private String destination;

  @FutureOrPresent private LocalDate travelDate;
  private LocalTime travelTime;

  @Min(1) private int passengers;
  @NotBlank private String classType;

  @Valid @NotNull private Customer customer;
  @Valid @NotNull private Payment payment;
}
