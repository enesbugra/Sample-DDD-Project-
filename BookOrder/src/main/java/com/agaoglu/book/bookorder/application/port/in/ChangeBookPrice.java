package com.agaoglu.book.bookorder.application.port.in;

import java.util.UUID;

public interface ChangeBookPrice{

    void execute(UUID bookId, double newPrice);
}
