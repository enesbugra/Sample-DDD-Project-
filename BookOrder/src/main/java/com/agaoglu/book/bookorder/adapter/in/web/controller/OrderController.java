package com.agaoglu.book.bookorder.adapter.in.web.controller;

import com.agaoglu.book.bookorder.adapter.in.web.dto.OrderDetailResponse;
import com.agaoglu.book.bookorder.adapter.in.web.dto.PlaceOrderRequest;
import com.agaoglu.book.bookorder.adapter.in.web.mapper.OrderMapper;
import com.agaoglu.book.bookorder.application.port.in.GetOrderDetailsUseCase;
import com.agaoglu.book.bookorder.application.port.in.PlaceOrderUseCase;
import com.agaoglu.book.bookorder.application.port.out.persistence.repository.BookRepository;
import com.agaoglu.book.bookorder.domain.model.Order;
import com.agaoglu.book.bookorder.domain.model.OrderId;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderMapper orderMapper;

    private final PlaceOrderUseCase placeOrderUseCase;

    private final GetOrderDetailsUseCase getOrderDetailsUseCase;

    private final BookRepository bookRepository;

    public OrderController(OrderMapper orderMapper, PlaceOrderUseCase placeOrderUseCase, GetOrderDetailsUseCase getOrderDetailsUseCase, BookRepository bookRepository) {
        this.orderMapper = orderMapper;
        this.placeOrderUseCase = placeOrderUseCase;
        this.getOrderDetailsUseCase = getOrderDetailsUseCase;
        this.bookRepository = bookRepository;
    }
    @PostMapping
    public OrderId placeOrder(@RequestBody PlaceOrderRequest placeOrderRequest) {
        Order order = orderMapper.toDomain(placeOrderRequest);
        return placeOrderUseCase.execute(order);
    }

    @GetMapping("/{id}")
    public OrderDetailResponse getOrderStatus(@PathVariable UUID id) {
        Order order = getOrderDetailsUseCase.execute(id);
        OrderDetailResponse orderDetailResponse = orderMapper.toOrderResponse(order);

        order.getOrderItems().forEach(item -> {
            bookRepository.findByIdBookEntity(item.getBookId()).ifPresent(bookEntity -> {
                orderDetailResponse.books().add(
                        new com.agaoglu.book.bookorder.adapter.in.web.dto.BookDetails(
                                bookEntity.getId().getId(),
                                bookEntity.getTitle(),
                                bookEntity.getAuthor(),
                                item.getQuantity(),
                                item.getQuantity() * bookEntity.getPrice()
                        )
                );
            });
        });
        return orderDetailResponse;
    }

}
