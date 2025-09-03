package com.sample.customerservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1")
public class CustomerServiceRestController {

    private static final Logger logger = LoggerFactory.getLogger(CustomerServiceRestController.class);

    @Autowired
    CustomerRepository customerRepository;


    @GetMapping("customers")
    public List<Customer> getAllCustomers() {

        return customerRepository.findAll();

    }
}
