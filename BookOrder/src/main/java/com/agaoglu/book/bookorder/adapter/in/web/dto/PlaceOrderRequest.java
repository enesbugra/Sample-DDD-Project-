package com.agaoglu.book.bookorder.adapter.in.web.dto;

import java.util.Map;
import java.util.UUID;

public record PlaceOrderRequest(CustomerRequest customer, Map<UUID, Integer> bookIdToQuantity) {
}
