package ra.spring_boot_session01.service;

import ra.spring_boot_session01.model.dto.BookPage;
import ra.spring_boot_session01.model.entity.Book;

import java.util.List;


public interface BookService {
BookPage getBooks(int page, int size, String search);
Book getBook(Long id);
boolean addBook(Book book);
boolean updateBook(Book book, Long id);
boolean deleteBook(Long id);
}
