package com.agaoglu.book.bookorder.application.port.out.persistence.repository;

import com.agaoglu.book.bookorder.domain.model.Order;
import com.agaoglu.book.bookorder.domain.model.OrderId;

import java.util.UUID;

public interface OrderRepository {

    OrderId saveOrder(Order order);

    Order getOrderById(UUID id);
}
