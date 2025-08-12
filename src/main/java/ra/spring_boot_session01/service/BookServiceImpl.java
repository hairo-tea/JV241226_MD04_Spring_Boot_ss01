package ra.spring_boot_session01.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.spring_boot_session01.model.dto.BookPage;
import ra.spring_boot_session01.model.entity.Book;
import ra.spring_boot_session01.repository.BookRepository;


import java.util.List;

@Service
@Transactional
public class BookServiceImpl implements BookService {
    @Autowired
    private BookRepository bookRepository;

    @Override
    public BookPage getBooks(int page, int size, String search) {
        List<Book> books = bookRepository.findAll(page, size, search);
        long totalElements = bookRepository.countTotalBooks(search);
        int totalPages = (int) Math.ceil((double) totalElements / size);
        return new BookPage(books, totalPages, totalElements);
    }

    @Override
    public Book getBook(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public boolean addBook(Book book) {
     Book newBook = new Book();
     newBook = bookRepository.save(book);
     return true;
    }

    @Override
    public boolean updateBook(Book book, Long id) {
        Book oldBook = bookRepository.findById(id);
        if (oldBook != null) {
            Book newBook = new Book();
            newBook = bookRepository.save(book);
            return true;
        }else {
            return false;
        }

    }

    @Override
    public boolean deleteBook(Long id) {
        Book book = bookRepository.findById(id);
        if (book != null) {
            bookRepository.deleteById(id);
            return true;
        }else {
            return false;
        }
    }
}
