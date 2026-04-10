package com.barber.barber.controller;

import com.barber.barber.entity.Appointment;
import com.barber.barber.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
@CrossOrigin(origins = "http://localhost:5173")

public class AppointmentController {

    @Autowired
    AppointmentService appointmentService;

    @PostMapping("/book")
    public ResponseEntity<String> saveAppointment ( @RequestBody Appointment appointment) {
        appointmentService.bookAppointment(appointment);
        return new ResponseEntity<>("Booking confirmed", HttpStatus.CREATED);
    }
}
