package com.agaoglu.book.bookorder.domain.model;

import java.io.Serializable;
import java.util.UUID;

public class OrderId implements Serializable {

    private UUID id;

    public OrderId(UUID id) {
        this.id = id;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }
}
