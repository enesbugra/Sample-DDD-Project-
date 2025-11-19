package com.agaoglu.book.bookorder.domain.model;

import java.io.Serializable;
import java.util.UUID;

public class CustomerId implements Serializable {

    private UUID id;

    public CustomerId(UUID id) {
        this.id = id;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }
}
