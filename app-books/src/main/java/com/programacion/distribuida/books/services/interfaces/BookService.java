package com.programacion.distribuida.books.services.interfaces;

import com.programacion.distribuida.books.dtos.BookDto;

import java.util.List;

public interface BookService {

     List<BookDto> findAll();

     BookDto findByIsbn(String isbn);
}
