
package com.telusko.SpringCRMWebApp.web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

import com.telusko.SpringCRMWebApp.model.Customer;
import com.telusko.SpringCRMWebApp.service.ICustomerService;

@Controller
public class CustomerController {

    @Autowired
    private ICustomerService service;

    // READ: Display all customers
    @GetMapping("/cxinfo")
    public String getAllcxData(Model model) {

        List<Customer> cxList = service.getCustomerInfo();

        model.addAttribute("customerList", cxList);

        return "CustomerInfo";
    }

    // CREATE: Open registration form
    @GetMapping("/addCustomer")
    public String showCustomerForm(Model model) {

        model.addAttribute("customer", new Customer());

        return "CustomerForm";
    }

    // CREATE: Submit registration form
    @PostMapping("/registerCustomer")
    public String registerCustomer(
            @ModelAttribute("customer") Customer customer) {

        service.registerCustomer(customer);

        return "redirect:/cxinfo";
    }

    // UPDATE: Open edit form
    @GetMapping("/editCustomer")
    public String editCustomer(
            @RequestParam("id") Integer id,
            Model model) {

        Customer customer = service.getCustomerById(id);

        if (customer == null) {
            return "redirect:/cxinfo";
        }

        model.addAttribute("customer", customer);

        return "UpdateCustomer";
    }

    // UPDATE: Submit edit form
    @PostMapping("/updateCustomer")
    public String updateCustomer(
            @ModelAttribute("customer") Customer customer) {

        service.updateCustomer(customer);

        return "redirect:/cxinfo";
    }

    // DELETE: Delete customer
    @GetMapping("/deleteCustomer")
    public String deleteCustomer(
            @RequestParam("id") Integer id) {

        service.deleteCustomer(id);

        return "redirect:/cxinfo";
    }
}
