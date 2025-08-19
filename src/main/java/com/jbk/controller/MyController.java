package com.jbk.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PutExchange;

@RestController
@RequestMapping("Amazon")
public class MyController {
	
	@RequestMapping(value = "/registration" ,method = RequestMethod.GET)
	public String registration() {
		
		return "Registration sucesfully";
	}
	
	@RequestMapping(value = "/addcart" ,method = RequestMethod.GET)
    public String addCart() {
		
		return "Cart added sucessfully";
	}
	
	@RequestMapping(value = "/getAllProducts" ,method = RequestMethod.POST)
    public String getAllProducts() {
        return "List of all products";
    }
	
	@RequestMapping(value = "/getProductById" ,method = RequestMethod.POST)
    public String getProductById() {
        return "Product details for ID: ";
    }
	
	@RequestMapping(value = "/getAllDeals" ,method = RequestMethod.PUT)
    public String getAllDeals() {
        return "Today's deals";
        
	}
	@RequestMapping(value = "/getAllOffer" ,method = RequestMethod.PUT)
    public String getAllOffer() {
        return "Today's offer";
        
	}
	
	
	@RequestMapping(value = "/Login" ,method = RequestMethod.DELETE)
     public String Login() {
		
		return "login sucessfully";
	 }
	
	@RequestMapping(value = "/addProduct" ,method = RequestMethod.DELETE)
	public String addProduct() {
        return "New product added: ";
    }
	
	@GetMapping("/getAllOrders")
    public String getAllOrders() {
        return "Fetching all orders..";
    }
	
	@GetMapping("/getCustomer/{id}")
    public String getCustomer() {
        return "Fetching customer details for ID: ";
	
	}
	 @PostMapping("/placeOrder")
	    public String placeOrder() {
	        return "Order placed: " ;

	 }
	 @PostMapping("/feedback")
	    public String feedback() {
	        return "Feedback submit sucessfully " ;

	 }
}