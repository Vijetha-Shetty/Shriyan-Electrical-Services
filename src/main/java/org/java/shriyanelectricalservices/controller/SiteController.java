package org.java.shriyanelectricalservices.controller;

import org.java.shriyanelectricalservices.entity.CustomerRequest;
import org.java.shriyanelectricalservices.repository.CustomerRequestRepository;
import org.java.shriyanelectricalservices.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SiteController {

    @Autowired
    private CustomerService customerService;
    @Autowired
    private CustomerRequestRepository repository;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/services")
    public String services() {
        return "services";
    }

    @GetMapping("/contact")
    public String contactPage(Model model) {
        model.addAttribute("customerRequest", new CustomerRequest());
        return "contact";
    }

    @PostMapping("/contact")
    public String submitContact(@ModelAttribute CustomerRequest customerRequest, Model model) {
        repository.save(customerRequest);
        model.addAttribute("success", true);
        model.addAttribute("customerRequest", new CustomerRequest());
        return "contact";
    }
}
