package com.dr.spring.finalex.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.dr.spring.finalex.domain.Reservation;
import com.dr.spring.finalex.repo.ReservationRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor 
public class ReservationService {

  private final ReservationRepository repo;

  public List<Reservation> all() { return repo.findAll(); }
  public Reservation get(String id) { return repo.findById(id).orElse(null); }
  public Reservation create(Reservation r) { return repo.save(r); }

  public Reservation update(String id, Reservation r) {
    r.setId(id);               
    return repo.save(r);
  }

  public void delete(String id) { repo.deleteById(id); }
}
