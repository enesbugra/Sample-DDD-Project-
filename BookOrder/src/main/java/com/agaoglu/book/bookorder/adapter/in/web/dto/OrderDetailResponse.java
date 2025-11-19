package com.agaoglu.book.bookorder.adapter.in.web.dto;

import java.util.List;
import java.util.UUID;

public record OrderDetailResponse(UUID orderId,
                                  CustomerDetails customer,
                                  List<BookDetails> books,
                                  double totalPrice) {

}
