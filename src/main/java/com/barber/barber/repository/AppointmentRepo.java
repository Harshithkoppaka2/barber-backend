package com.barber.barber.repository;

import com.barber.barber.entity.Appointment;
import com.barber.barber.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppointmentRepo extends JpaRepository<Appointment, Integer> {


}
