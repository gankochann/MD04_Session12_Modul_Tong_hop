package ra.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ra.com.dto.CustomerDto;
import ra.com.dto.CustomerLoginDto;
import ra.com.model.Customer;
import ra.com.model.CustomerLogin;
import ra.com.model.ROLE;
import ra.com.service.CustomerService;

import javax.validation.Valid;

@Controller
@RequestMapping("/auth")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping("/register")
    public String showRegisterForm(Model model){
        model.addAttribute("customer", new CustomerDto());
        return "register";
    }

    @PostMapping("/register")
    public String registerCustomer(@Valid @ModelAttribute("customer") CustomerDto customerDto, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return "register";
        }
        //kiem tra loi khi trung email
        boolean result = customerService.saveCustomer(customerDto , bindingResult);
        if(bindingResult.hasErrors()){
            return "register";
        }
        if(result){
            return "redirect:/auth/login";
        }else {
            return "error";
        }
    }

    @GetMapping("/login")
    public String showFormLogin(Model model){
        model.addAttribute("customer" , new CustomerLoginDto());
        return "login";
    }

    @PostMapping("/login")
    public String login(@Valid @ModelAttribute("customer") CustomerLoginDto customerLoginDto, BindingResult bindingResult, Model model){
        if(bindingResult.hasErrors()){
            return "login";
        }
        Customer customer = customerService.login(customerLoginDto);
        if(customer == null){
            model.addAttribute("customer" , customerLoginDto);
            return "login";
        }else {
            CustomerLogin.customer = customer;
            if(customer.getRole().equals(ROLE.ADMIN)){
                return "redirect:/books/findall";
            }else {
                return "redirect:/home/findall";
            }
        }
    }

}
