package ra.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.Errors;
import ra.com.dto.CustomerDto;
import ra.com.dto.CustomerLoginDto;
import ra.com.model.Customer;
import ra.com.model.ROLE;
import ra.com.repositori.ipm.CustomerIpm;

import javax.transaction.Transactional;


@Service
public class CustomerService {
    @Autowired
    private CustomerIpm customerIpm;
    @Transactional
    public boolean saveCustomer(CustomerDto customerDto , Errors errors){
        boolean isExist = customerIpm.isExistCustomerNameCreate(customerDto.getEmail());
        if (isExist) {
            //khi ton tai them loi vao binding
            errors.rejectValue("email", "Dulicate", "email da ton tai");
            return false;
        }
        //neu chua ton tai chuyen tu dto --> entyti
        Customer customer = new Customer(
                customerDto.getId(),
                customerDto.getCustomerName(),
                customerDto.getEmail(),
                customerDto.getPassword(),
                customerDto.getPhone(),
                ROLE.CUSTOMER
        );
        return customerIpm.save(customer);
    }
    @Transactional
    public Customer login(CustomerLoginDto customerLogin){
        return customerIpm.login(customerLogin.getEmail(), customerLogin.getPassword());
    }
}
