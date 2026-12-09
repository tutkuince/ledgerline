package com.ledgerline.customerservice.service;

import com.ledgerline.customerservice.dto.CustomerCreatedResponse;
import com.ledgerline.customerservice.dto.CustomerRequest;
import com.ledgerline.customerservice.mapper.CustomerMapper;
import com.ledgerline.customerservice.model.Customer;
import com.ledgerline.customerservice.model.KycStatus;
import com.ledgerline.customerservice.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper  customerMapper;

    public CustomerCreatedResponse create(CustomerRequest customerRequest) {
        Customer entity = customerMapper.toEntity(customerRequest);
        entity.setActive(Boolean.FALSE);
        entity.setKycStatus(KycStatus.PENDING);
        entity.setRequestFingerprint("abc");
        Customer savedCustomer = customerRepository.saveAndFlush(entity);
        return customerMapper.toCustomerCreatedResponse(savedCustomer);
    }
}
