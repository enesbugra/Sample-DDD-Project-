package com.agaoglu.book.bookorder.adapter.out.persistence.mapper;

import com.agaoglu.book.bookorder.adapter.out.persistence.entity.BookEntity;
import com.agaoglu.book.bookorder.adapter.out.persistence.entity.OrderBookRelationEntity;
import com.agaoglu.book.bookorder.adapter.out.persistence.entity.OrderEntity;
import com.agaoglu.book.bookorder.domain.model.Order;
import com.agaoglu.book.bookorder.domain.model.OrderId;
import com.agaoglu.book.bookorder.domain.model.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;
import java.util.UUID;

@Mapper(componentModel = "spring", uses = {CustomerPersistenceMapper.class})
public interface OrderPersistenceMapper {

    @Mapping(target = "id", source = "id", qualifiedByName = "orderIdToUuid")
    @Mapping(target = "customerEntity", source = "customer")
    @Mapping(target = "orderBookRelationEntity", expression = "java(orderBookRelationEntitiesFromOrder(order))")
    OrderEntity toEntity(Order order);

    @Mapping(target = "id", source = "id", qualifiedByName = "uuidToOrderId")
    @Mapping(target = "customer", source = "customerEntity")
    @Mapping(target = "orderItems", expression = "java(orderItemsFromEntity(orderEntity))")
    Order toDomain(OrderEntity orderEntity);

    @Named("orderIdToUuid")
    default UUID orderIdToUuid(OrderId id) {
        return id != null ? id.getId() : null;
    }

    @Named("uuidToOrderId")
    default OrderId uuidToOrderId(UUID id) {
        return id != null ? new OrderId(id) : null;
    }

    default List<OrderBookRelationEntity> orderBookRelationEntitiesFromOrder(Order order) {
        List<OrderBookRelationEntity> relations = new java.util.ArrayList<>();
        order.getOrderItems().forEach(item -> {
            OrderBookRelationEntity relation = new OrderBookRelationEntity();
            BookEntity newBook = new BookEntity();
            newBook.setId(item.getBookId());
            relation.setBookEntity(newBook);
            relation.setQuantity(item.getQuantity());
            relation.setPrice(item.getPrice());
            relations.add(relation);
        });

        return relations;
    }

    default List<OrderItem> orderItemsFromEntity(OrderEntity orderEntity) {
        List<OrderItem> items = new java.util.ArrayList<>();
        orderEntity.getOrderBookRelationEntity().forEach(relation -> items.add(new OrderItem(relation.getBookEntity().getId(), relation.getQuantity())));
        return items;
    }
}
