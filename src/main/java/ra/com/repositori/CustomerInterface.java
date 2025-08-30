package ra.com.repositori;

import ra.com.model.Customer;

public interface CustomerInterface {
    boolean isExistCustomerNameCreate(String email);

    boolean save(Customer customer);

    Customer login(String email , String password);

    Customer findCustomerById(long id);
}
