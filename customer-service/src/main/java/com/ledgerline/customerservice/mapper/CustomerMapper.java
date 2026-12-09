package com.ledgerline.customerservice.mapper;

import com.ledgerline.customerservice.dto.CustomerCreatedResponse;
import com.ledgerline.customerservice.dto.CustomerRequest;
import com.ledgerline.customerservice.dto.UpdateCustomerRequest;
import com.ledgerline.customerservice.model.Customer;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    Customer toEntity(CustomerRequest customerRequest);
    CustomerRequest toResponse(Customer customer);
    CustomerCreatedResponse toCustomerCreatedResponse(Customer customer);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateCustomerFromRequest(UpdateCustomerRequest request, @MappingTarget Customer customer);
}
