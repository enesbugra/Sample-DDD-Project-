package com.agaoglu.book.bookorder.application.port.in;

import com.agaoglu.book.bookorder.domain.model.Order;
import com.agaoglu.book.bookorder.domain.model.OrderId;

public interface PlaceOrderUseCase {

    OrderId execute(Order order);
}
