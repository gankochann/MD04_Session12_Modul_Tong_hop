package ra.com.repositori.ipm;

import org.springframework.stereotype.Repository;
import ra.com.model.Customer;
import ra.com.repositori.CustomerInterface;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;
@Repository
public class CustomerIpm implements CustomerInterface {
    @PersistenceContext
    private EntityManager entityManager;
    @Override
    public boolean isExistCustomerNameCreate(String email) {
        List<Customer> listCustomer = entityManager.createQuery("from Customer c where email like :email", Customer.class)
                .setParameter("email" , email).getResultList();
        return !listCustomer.isEmpty();
    }

    @Override
    public boolean save(Customer customer) {
        try {
            entityManager.persist(customer);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Customer login(String email, String password) {
        Customer customer = null;
       try {
           customer = entityManager.createQuery("from Customer c where c.email like :email and c.password like :password", Customer.class)
                   .setParameter("email" , email)
                   .setParameter("password" , password)
                   .getSingleResult();
       }catch (Exception e){
           e.printStackTrace();
       }
       return customer;
    }

    @Override
    public Customer findCustomerById(long id) {
        Customer customer = entityManager.createQuery("from Customer c where c.id =: id", Customer.class)
                .setParameter("id", id).getSingleResult();
        return customer;
    }
}
