package com.agaoglu.book.bookorder.adapter.in.web.dto;

import java.util.UUID;

public record BookDetails(UUID id, String title, String author, int quantity, double price) {
}
