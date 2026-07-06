package com.devops.ordermanagement.service;

import com.devops.ordermanagement.entity.Customer;
import java.util.List;

public interface CustomerService {
    Customer createCustomer(Customer customer);
    List<Customer> getAllCustomers();
}