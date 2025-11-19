package com.agaoglu.book.bookorder.application.port.in;

import com.agaoglu.book.bookorder.adapter.in.web.dto.OrderDetailResponse;
import com.agaoglu.book.bookorder.domain.model.Order;

import java.util.UUID;

public interface GetOrderDetailsUseCase {

    Order execute(UUID id);
}
