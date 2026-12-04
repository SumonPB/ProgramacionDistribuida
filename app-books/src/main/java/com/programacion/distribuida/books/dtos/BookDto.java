package com.programacion.distribuida.books.dtos;

import com.programacion.distribuida.books.db.Book;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * DTO for {@link Book}
 */
@Setter
@Getter
@ToString
@Builder
public class BookDto {
    private String isbn;
    private String title;
    private BigDecimal price;
    private Integer inventorySold;
    private Integer inventorySupplier;
    private List<AuthorDto> authors;
}