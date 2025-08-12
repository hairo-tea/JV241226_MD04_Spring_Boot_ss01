package ra.spring_boot_session01.repository;


import ra.spring_boot_session01.model.entity.Book;

import java.util.List;

public interface BookRepository {
     List<Book> findAll(int page, int size, String search);
     Book findById(long id);
     Book save(Book book);
     boolean deleteById(long id);
     long countTotalBooks(String search);






}
