package ra.com.repositori;

import ra.com.model.Books;

import java.util.List;

public interface BookInterface {
    List<Books> findAllBooks();

    Books findBookById(long id);

    boolean save(Books books);

    boolean update(Books books);

    boolean delete(long id);
}
