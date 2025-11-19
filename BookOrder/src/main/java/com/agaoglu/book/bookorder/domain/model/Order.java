package com.agaoglu.book.bookorder.domain.model;

import com.agaoglu.book.bookorder.domain.exception.BookNotFoundException;

import java.util.List;

public class Order {

    private OrderId id;

    private List<OrderItem> orderItems;

    private Customer customer;

    private double totalPrice;

    public OrderId getId() {
        return id;
    }

    public void setId(OrderId id) {
        this.id = id;
    }

    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void validateAndApplyStock(List<Book> availableBooks) {
        for (OrderItem item : orderItems) {
            Book book = availableBooks.stream()
                    .filter(b -> b.getId().getId().equals(item.getBookId()))
                    .findFirst()
                    .orElseThrow(() -> new BookNotFoundException("Book not found: " + item.getBookId()));
            item.setPrice(book.getPrice() * item.getQuantity());
            book.decrementStock(item.getQuantity());
        }
        setTotalPrice();
    }

    private void setTotalPrice() {
        this.totalPrice = orderItems.stream()
                .mapToDouble(OrderItem::getPrice)
                .sum();
    }
}
