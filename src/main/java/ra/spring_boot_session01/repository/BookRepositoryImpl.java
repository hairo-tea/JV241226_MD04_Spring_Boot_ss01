package ra.spring_boot_session01.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import ra.spring_boot_session01.model.entity.Book;

import java.util.List;

@Repository
public class BookRepositoryImpl implements BookRepository {
    @PersistenceContext
    private EntityManager em;

    @Override
    public List<Book> findAll(int page, int size, String search) {
        int offset = (page - 1) * size;
        if (search == null || search.isEmpty()) {
            return em.createQuery("select b from Book b", Book.class)
                    .setFirstResult(offset)
                    .setMaxResults(size)
                    .getResultList();
        } else {
            return em.createQuery("select b from Book b where b.title like :search or b.author like :search", Book.class)
                    .setParameter("search", "%" + search + "%")
                    .setFirstResult(offset)
                    .setMaxResults(size)
                    .getResultList();
        }
    }

    @Override
    public Book findById(long id) {
        return em.find(Book.class, id);
    }

    @Override
    public Book save(Book book) {
        return em.merge(book);
    }

    @Override
    public boolean deleteById(long id) {
        try {
            em.remove(em.find(Book.class, id));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public long countTotalBooks(String search) {
        if (search == null || search.isEmpty()) {
            return em.createQuery("select  count (*) from Book ", Long.class)
                    .getSingleResult();
        } else {
            return em.createQuery("select  count (*) from Book b where  b.title like :search or b.author like :search", Long.class)
                    .setParameter("search", "%" + search + "%")
                    .getSingleResult();
        }
    }
}
