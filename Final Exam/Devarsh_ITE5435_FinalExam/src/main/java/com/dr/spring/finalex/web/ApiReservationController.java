package com.dr.spring.finalex.web;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.dr.spring.finalex.domain.Reservation;
import com.dr.spring.finalex.service.ReservationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ApiReservationController {

  private final ReservationService service;

  @GetMapping
  public List<Reservation> list() { return service.all(); }

  @GetMapping("/{id}")
  public ResponseEntity<Reservation> get(@PathVariable String id) {
    var r = service.get(id);
    return (r == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(r);
  }

  @PostMapping
  public ResponseEntity<Reservation> create(@Valid @RequestBody Reservation r) {
    return ResponseEntity.ok(service.create(r));
  }

  @PutMapping("/{id}")
  public ResponseEntity<Reservation> update(@PathVariable String id, @Valid @RequestBody Reservation r) {
    return ResponseEntity.ok(service.update(id, r));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable String id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
