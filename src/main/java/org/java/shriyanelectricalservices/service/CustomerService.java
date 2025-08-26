package org.java.shriyanelectricalservices.service;

import org.java.shriyanelectricalservices.entity.CustomerRequest;
import org.java.shriyanelectricalservices.repository.CustomerRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRequestRepository customerRequestRepository;

    public CustomerService(CustomerRequestRepository customerRequestRepository) {
        this.customerRequestRepository = customerRequestRepository;
    }

    // Save a new customer request
    public CustomerRequest saveRequest(CustomerRequest request) {
        return customerRequestRepository.save(request);
    }

    // Get all requests (for admin)
    public List<CustomerRequest> getAllRequests() {
        return customerRequestRepository.findAll();
    }

    // Update request status
    public CustomerRequest updateStatus(Long id, String status, long amount) {
        CustomerRequest request = customerRequestRepository.findById(id).orElseThrow();
        request.setStatus(status);
        request.setAmount(amount);
        return customerRequestRepository.save(request);
    }
}
