package com.barber.barber.service;

import com.barber.barber.entity.Appointment;
import com.barber.barber.entity.Product;
import com.barber.barber.entity.User;
import com.barber.barber.repository.AppointmentRepo;
import com.barber.barber.repository.ProductRepo;
import com.barber.barber.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalTime;

@Service
public class AppointmentService {


    @Autowired
    AppointmentRepo appointmentRepo;

    @Autowired
    ProductRepo productRepo;

    @Autowired
    UserRepo userRepo;


    public void  bookAppointment(Appointment appointment){



        User newUser = new User();
        newUser.setFirstname(appointment.getUser().getFirstname());
        newUser.setLastname(appointment.getUser().getLastname());
        newUser.setUemail(appointment.getUser().getUemail());

        User savedUser = userRepo.save(newUser);

        // 2. Get service (must already exist)
        int pid = appointment.getProduct().getPid();

        Product product = productRepo.findById(pid)
                .orElseThrow(() -> new RuntimeException("Service not found"));

        // 3. Create appointment
        Appointment appt = new Appointment();
        appt.setUser(savedUser);
        appt.setProduct(product);
        appt.setTime(LocalTime.now());
        appt.setDate(appointment.getDate());

        appointmentRepo.save(appt);


    }


}