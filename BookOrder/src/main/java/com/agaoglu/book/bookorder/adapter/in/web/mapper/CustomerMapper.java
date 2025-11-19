package com.agaoglu.book.bookorder.adapter.in.web.mapper;

import com.agaoglu.book.bookorder.adapter.in.web.dto.CustomerDetails;
import com.agaoglu.book.bookorder.adapter.in.web.dto.CustomerRequest;
import com.agaoglu.book.bookorder.domain.model.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    @Mapping(target = "id", ignore = true)
    Customer toDomain(CustomerRequest customerRequest);

    @Mapping(target = "id", expression = "java(customer.getId().getId())")
    CustomerDetails toCustomerDetails(Customer customer);
}
