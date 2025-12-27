package com.springbootLib.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springbootLib.models.ContactMech;

public interface ContactMechRepository extends JpaRepository<ContactMech, Integer> {

	List<ContactMech> findByCustomerCustomerId(Integer customerId);
}
