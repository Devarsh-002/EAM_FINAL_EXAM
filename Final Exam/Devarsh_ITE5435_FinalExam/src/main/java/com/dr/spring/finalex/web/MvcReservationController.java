package com.dr.spring.finalex.web;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.dr.spring.finalex.domain.*;
import com.dr.spring.finalex.service.ReservationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class MvcReservationController {

  private final ReservationService service;
  private final ObjectMapper objectMapper;

  @GetMapping("/")
  public String home() { return "redirect:/reservations/new"; }

  @GetMapping("/reservations/new")
  public String showForm(Model model) {
    var r = new Reservation();
    r.setCustomer(new Customer());
    r.setPayment(new Payment());
    model.addAttribute("reservation", r);
    return "reservation_form";
  }

  @PostMapping("/reservations")
  public String submit(@Valid @ModelAttribute("reservation") Reservation reservation,
                       BindingResult errors,
                       Model model) throws JsonProcessingException {
    if (errors.hasErrors()) return "reservation_form";

    var saved = service.create(reservation);
    String json = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(saved);

    model.addAttribute("json", json);
    model.addAttribute("reservations", service.all());
    return "reservation_success";
  }
}
