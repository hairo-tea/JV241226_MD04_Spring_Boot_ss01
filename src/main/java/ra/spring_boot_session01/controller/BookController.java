package ra.spring_boot_session01.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ra.spring_boot_session01.model.dto.BookPage;
import ra.spring_boot_session01.model.entity.Book;
import ra.spring_boot_session01.service.BookService;

@Controller
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookService bookService;

    @GetMapping
    public String getBooks(
            @RequestParam(required = false) String search,
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "5") int size,
            Model model) {
        BookPage bookPage = bookService.getBooks(page, size, search);
        model.addAttribute("books", bookPage.getBooks());
        model.addAttribute("page", page);
        model.addAttribute("search", search);
        model.addAttribute("totalPages", bookPage.getTotalPages());
        return "bookList";

    }

    @GetMapping("/add")
    public String showAddBook(Model model) {
        model.addAttribute("book", new Book());
        return "addBook";
    }

    @PostMapping("/add")
    public String addBook(@ModelAttribute("book") Book book, Model model) {
        bookService.addBook(book);
        return "redirect:/books";
    }
    @GetMapping("/edit/{id}")
    public String showEditBook(@PathVariable long id, Model model) {
        Book book = bookService.getBook(id);
        model.addAttribute("book", book);
        return "editBook";
    }
    @PostMapping("/edit/{id}")
    public String editBook(
            @PathVariable long id,
            @ModelAttribute("book") Book book, Model model) {
        bookService.updateBook(book, id);
        return "redirect:/books";
    }
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable long id, Model model) {
        bookService.deleteBook(id);
        return "redirect:/books";
    }
}
