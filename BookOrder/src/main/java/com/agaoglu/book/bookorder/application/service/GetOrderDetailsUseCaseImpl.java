package com.agaoglu.book.bookorder.application.service;

import com.agaoglu.book.bookorder.application.port.in.GetOrderDetailsUseCase;
import com.agaoglu.book.bookorder.application.port.out.persistence.repository.OrderRepository;
import com.agaoglu.book.bookorder.domain.model.Order;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class GetOrderDetailsUseCaseImpl implements GetOrderDetailsUseCase {

    private final OrderRepository orderRepository;

    public GetOrderDetailsUseCaseImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public Order execute(UUID id) {
        Order order = orderRepository.getOrderById(id);
        return order;
    }
}
