
package com.telusko.SpringCRMWebApp.service;

import java.util.List;
import com.telusko.SpringCRMWebApp.model.Customer;

public interface ICustomerService {

    List<Customer> getCustomerInfo();

    void registerCustomer(Customer customer);

    Customer getCustomerById(Integer id);

    void updateCustomer(Customer customer);

    void deleteCustomer(Integer id);
}

