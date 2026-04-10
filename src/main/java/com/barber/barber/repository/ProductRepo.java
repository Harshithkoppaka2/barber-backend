package com.barber.barber.repository;

import com.barber.barber.entity.Product;
import com.barber.barber.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> {
}
