package com.dr.spring.finalex.repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.dr.spring.finalex.domain.Reservation;

public interface ReservationRepository extends MongoRepository<Reservation, String> { }
