package com.agaoglu.book.bookorder.application.service;

import com.agaoglu.book.bookorder.application.port.in.PlaceOrderUseCase;
import com.agaoglu.book.bookorder.application.port.out.persistence.repository.BookRepository;
import com.agaoglu.book.bookorder.application.port.out.persistence.repository.OrderRepository;
import com.agaoglu.book.bookorder.domain.model.Book;
import com.agaoglu.book.bookorder.domain.model.Order;
import com.agaoglu.book.bookorder.domain.model.OrderId;
import com.agaoglu.book.bookorder.domain.model.OrderItem;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class PlaceOrderUseCaseImpl implements PlaceOrderUseCase {

    private final OrderRepository orderRepository;

    private final BookRepository bookRepository;

    public PlaceOrderUseCaseImpl(OrderRepository orderRepository, BookRepository bookRepository) {
        this.orderRepository = orderRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    @Transactional
    public OrderId execute(Order order) {
        List<UUID> bookIds = order.getOrderItems().stream().map(OrderItem::getBookId).toList();
        List<Book> booksByIds = bookRepository.findBooksByIds(bookIds);
        order.validateAndApplyStock(booksByIds);
        booksByIds.forEach(bookRepository::saveBook);
        return orderRepository.saveOrder(order);
    }
}
