package phattrienungdungj2ee.bai3.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import phattrienungdungj2ee.bai3.model.Book;

@Service
public class BookService {

    private List<Book> books = new ArrayList<>();
    private Long nextId = 1L; // auto increment id

    // Lấy tất cả sách
    public List<Book> getAllBooks() {
        return books;
    }

    // Lấy theo id (dùng Optional giống slide)
    public Optional<Book> getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id)).findFirst();
    }

    // Thêm sách (tự set id)
    public void addBook(Book book) {
        book.setId(nextId++);
        books.add(book);
    }

    // Cập nhật sách
    public void updateBook(Book updatedBook) {
        books.stream()
                .filter(book -> book.getId().equals(updatedBook.getId()))
                .findFirst()
                .ifPresent(book -> {
                    book.setTitle(updatedBook.getTitle());
                    book.setAuthor(updatedBook.getAuthor());
                });
    }

    // Xóa sách
    public void deleteBook(Long id) {
        books.removeIf(book -> book.getId().equals(id));
    }
}
