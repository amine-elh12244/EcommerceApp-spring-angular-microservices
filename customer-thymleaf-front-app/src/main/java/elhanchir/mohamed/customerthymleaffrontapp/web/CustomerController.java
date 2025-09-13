package elhanchir.mohamed.customerthymleaffrontapp.web;

import elhanchir.mohamed.customerthymleaffrontapp.entites.Customer;
import elhanchir.mohamed.customerthymleaffrontapp.repositories.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@AllArgsConstructor
public class CustomerController {
    private CustomerRepository customerRepository;

    @GetMapping("/customers")
    public String customers(Model model) {
        List<Customer> customerList=customerRepository.findAll();
        model.addAttribute("customers", customerList);
        return "customers";
    }

    @GetMapping("/auth")
    @ResponseBody
    public Authentication authentication(Authentication authentication) {
        return authentication;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/notAutorized")
    public String notAutorized() {
        return "notAuthorized";
    }






}