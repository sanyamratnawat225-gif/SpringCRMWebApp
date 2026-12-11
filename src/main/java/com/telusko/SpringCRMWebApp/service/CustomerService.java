
package com.telusko.SpringCRMWebApp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.telusko.SpringCRMWebApp.model.Customer;
import com.telusko.SpringCRMWebApp.repo.ICustomerRepo;

@Service
public class CustomerService implements ICustomerService {

    @Autowired
    private ICustomerRepo repo;

    @Override
    public List<Customer> getCustomerInfo() {
        List<Customer> list = new ArrayList<>();
        repo.findAll().forEach(list::add);
        return list;
    }

    @Override
    public void registerCustomer(Customer customer) {
        repo.save(customer);
    }

    @Override
    public Customer getCustomerById(Integer id) {
        return repo.findById(id).orElse(null);
    }



@Override
public void updateCustomer(Customer customer) {
    repo.save(customer);
}

@Override
public void deleteCustomer(Integer id) {
    repo.deleteById(id);
}

}

