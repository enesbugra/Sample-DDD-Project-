package com.agaoglu.book.bookorder.adapter.out.persistence.repository;

import com.agaoglu.book.bookorder.adapter.out.persistence.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaOrderRepository extends JpaRepository<OrderEntity, UUID> {
}
