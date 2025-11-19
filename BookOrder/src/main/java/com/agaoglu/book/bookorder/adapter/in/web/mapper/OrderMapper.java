package com.agaoglu.book.bookorder.adapter.in.web.mapper;

import com.agaoglu.book.bookorder.adapter.in.web.dto.OrderDetailResponse;
import com.agaoglu.book.bookorder.adapter.in.web.dto.PlaceOrderRequest;
import com.agaoglu.book.bookorder.domain.model.Order;
import com.agaoglu.book.bookorder.domain.model.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {CustomerMapper.class})
public interface OrderMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "orderItems", expression = "java(mapBooks(placeOrderRequest.bookIdToQuantity()))")
    Order toDomain(PlaceOrderRequest placeOrderRequest);

    default List<OrderItem> mapBooks(java.util.Map<java.util.UUID, Integer> bookIdToQuantity) {
         return bookIdToQuantity.entrySet().stream()
                .map(entry -> new OrderItem(entry.getKey(), entry.getValue()))
                .toList();
    }

    @Mapping(target = "orderId", expression = "java(order.getId().getId())")
    @Mapping(target = "books", expression = "java(new java.util.ArrayList<>())")
    OrderDetailResponse toOrderResponse(Order order);

}
