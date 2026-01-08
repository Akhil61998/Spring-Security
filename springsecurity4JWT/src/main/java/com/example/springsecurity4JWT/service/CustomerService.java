package com.example.springsecurity4JWT.service;


import com.example.springsecurity4JWT.entity.Customer;
import com.example.springsecurity4JWT.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {

    @Autowired
    private final CustomerRepository customerRepository;


    public String registerUser(Customer  customer) throws Exception{
try {
    Customer savedCustomer= customerRepository.save(customer);
    return "Register successfully";
}
catch(Exception e){
    return "An error occurred while saving the customer" + e.getMessage();
}}

}
