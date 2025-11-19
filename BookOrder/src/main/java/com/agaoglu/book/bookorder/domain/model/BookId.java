package com.agaoglu.book.bookorder.domain.model;

import java.io.Serializable;
import java.util.UUID;

public class BookId implements Serializable {

    private UUID id;

    public BookId(UUID id) {
        this.id = id;
    }

    public BookId() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }
}
