package com.agaoglu.book.bookorder.adapter.out.persistence.repository;

import com.agaoglu.book.bookorder.adapter.out.persistence.entity.BookEntity;
import com.agaoglu.book.bookorder.adapter.out.persistence.entity.OrderEntity;
import com.agaoglu.book.bookorder.adapter.out.persistence.mapper.OrderPersistenceMapper;
import com.agaoglu.book.bookorder.application.port.out.persistence.repository.OrderRepository;
import com.agaoglu.book.bookorder.domain.exception.OrderNotFound;
import com.agaoglu.book.bookorder.domain.model.Order;
import com.agaoglu.book.bookorder.domain.model.OrderId;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class OrderRepositoryImpl implements OrderRepository {

    private final JpaOrderRepository jpaOrderRepository;

    private final OrderPersistenceMapper orderPersistenceMapper;

    private final EntityManager entityManager;

    public OrderRepositoryImpl(JpaOrderRepository jpaOrderRepository, OrderPersistenceMapper orderPersistenceMapper, EntityManager entityManager) {
        this.jpaOrderRepository = jpaOrderRepository;
        this.orderPersistenceMapper = orderPersistenceMapper;
        this.entityManager = entityManager;
    }

    @Override
    public OrderId saveOrder(Order order) {
        OrderEntity orderEntity = orderPersistenceMapper.toEntity(order);
        orderEntity.getOrderBookRelationEntity().forEach(relation ->  {
            relation.setOrderEntity(orderEntity);
            relation.setBookEntity(entityManager.getReference(BookEntity.class, relation.getBookEntity().getId()));
        });
        OrderEntity savedEntity = jpaOrderRepository.save(orderEntity);
        order = orderPersistenceMapper.toDomain(savedEntity);
        return order.getId();
    }

    @Override
    public Order getOrderById(UUID id) {
        OrderEntity orderEntity = jpaOrderRepository.findById(id).orElseThrow(() -> new OrderNotFound("Order not found"));
        return orderPersistenceMapper.toDomain(orderEntity);
    }
}
