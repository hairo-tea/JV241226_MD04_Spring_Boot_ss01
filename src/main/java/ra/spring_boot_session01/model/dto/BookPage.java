package ra.spring_boot_session01.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ra.spring_boot_session01.model.entity.Book;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class BookPage {
    private List<Book> books;
    private int totalPages;
    private long totalElements;
}
