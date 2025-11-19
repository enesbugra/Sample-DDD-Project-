package com.agaoglu.book.bookorder.adapter.out.persistence.mapper;

import com.agaoglu.book.bookorder.adapter.out.persistence.entity.CustomerEntity;
import com.agaoglu.book.bookorder.domain.model.Customer;
import com.agaoglu.book.bookorder.domain.model.CustomerId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.UUID;

@Mapper(componentModel = "spring")
public interface CustomerPersistenceMapper {

    @Mapping(target = "id", source = "id", qualifiedByName = "customerIdToUuid")
    CustomerEntity toEntity(Customer customer);

    @Mapping(target = "id", source = "id", qualifiedByName = "uuidToCustomerId")
    Customer toDomain(CustomerEntity customerEntity);

    @Named("customerIdToUuid")
    default UUID customerIdToUuid(CustomerId id) {
        return id != null ? id.getId() : null;
    }

    @Named("uuidToCustomerId")
    default CustomerId uuidToCustomerId(UUID id) {
        return id != null ? new CustomerId(id) : null;
    }
}
