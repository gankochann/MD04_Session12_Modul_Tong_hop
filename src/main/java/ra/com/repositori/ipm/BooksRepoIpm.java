package ra.com.repositori.ipm;

import org.springframework.stereotype.Repository;
import ra.com.model.Books;
import ra.com.repositori.BookInterface;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;
@Repository
public class BooksRepoIpm implements BookInterface {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Books> findAllBooks() {
        List<Books> booksList = entityManager.createQuery("from Books  b", Books.class).getResultList();
        return booksList;
    }

    @Override
    public Books findBookById(long id) {
        Books books = entityManager.createQuery("from Books b where b.id =: id", Books.class)
                .setParameter("id",id).getSingleResult();
        return books;
    }

    @Override
    public boolean save(Books books) {
        try {
            entityManager.persist(books);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean update(Books books) {
        try {
            entityManager.merge(books);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean delete(long id) {
        Books book = findBookById(id);
        try {
            entityManager.remove(book);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
}
