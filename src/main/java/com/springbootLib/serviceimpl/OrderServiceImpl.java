package com.springbootLib.serviceimpl;



import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.springbootLib.models.ContactMech;
import com.springbootLib.models.Customer;
import com.springbootLib.models.OrderHeader;
import com.springbootLib.models.OrderItem;
import com.springbootLib.models.Product;
import com.springbootLib.repository.ContactMechRepository;
import com.springbootLib.repository.CustomerRepository;
import com.springbootLib.repository.OrderHeaderRepository;
import com.springbootLib.repository.OrderItemRepository;
import com.springbootLib.repository.ProductRepository;
import com.springbootLib.service.OrderService;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderServiceImpl implements OrderService {

	@Autowired
	private OrderHeaderRepository orderHeaderRepository;
	
	@Autowired
    private OrderItemRepository orderItemRepository;
	
	@Autowired
    private CustomerRepository customerRepository;
	
	@Autowired
    private ProductRepository productRepository;
	
	@Autowired
    private ContactMechRepository contactMechRepository;
	
	

    // ---------------- CREATE ORDER ----------------
	
	@Override
	@Transactional
	public OrderHeader createOrder(OrderHeader orderHeader) {

	    // 1. Validate Customer
	    Customer customer = customerRepository.findById(
	            orderHeader.getCustomer().getCustomerId()
	    ).orElseThrow(() -> new EntityNotFoundException("Customer not found"));

	    // 2. Validate Shipping Contact
	    ContactMech shipping = contactMechRepository.findById(
	            orderHeader.getShippingContactMech().getContactMechId()
	    ).orElseThrow(() -> new EntityNotFoundException("Shipping contact not found"));

	    // Validate Billing Contact
	    ContactMech billing = contactMechRepository.findById(
	            orderHeader.getBillingContactMech().getContactMechId()
	    ).orElseThrow(() -> new EntityNotFoundException("Billing contact not found"));

	    //      Set validated references
	    orderHeader.setCustomer(customer);
	    orderHeader.setShippingContactMech(shipping);
	    orderHeader.setBillingContactMech(billing);

	    //  Handle Order Items (IMPORTANT)
	    if (orderHeader.getOrderItems() != null) {
	        for (OrderItem item : orderHeader.getOrderItems()) {

	            // Validate product
	            Product product = productRepository.findById(
	                    item.getProduct().getProductId()
	            ).orElseThrow(() -> new EntityNotFoundException("Product not found"));

	            // Set managed references
	            item.setProduct(product);

	            // MOST IMPORTANT LINE (fixes order_id null issue)
	            item.setOrderHeader(orderHeader);
	        }
	    }

	    // 6. Save ONLY the parent
	    return orderHeaderRepository.save(orderHeader);
	}


    //  GET ORDER 
    @Override
    @Transactional(readOnly = true)
    public OrderHeader getOrderById(Integer orderId) {
        return orderHeaderRepository.findById(orderId)
                .orElseThrow(() -> new EntityNotFoundException("Order not found"));
    }

    //  UPDATE ORDER -
    @Override
    public OrderHeader updateOrder(Integer orderId, OrderHeader orderHeader) {

        OrderHeader existingOrder = getOrderById(orderId);

        if (orderHeader.getShippingContactMech() != null) {
            ContactMech shipping = contactMechRepository.findById(
                    orderHeader.getShippingContactMech().getContactMechId()
            ).orElseThrow(() -> new EntityNotFoundException("Shipping contact not found"));
            existingOrder.setShippingContactMech(shipping);
        }

        if (orderHeader.getBillingContactMech() != null) {
            ContactMech billing = contactMechRepository.findById(
                    orderHeader.getBillingContactMech().getContactMechId()
            ).orElseThrow(() -> new EntityNotFoundException("Billing contact not found"));
            existingOrder.setBillingContactMech(billing);
        }

        return orderHeaderRepository.save(existingOrder);
    }

    // -- DELETE ORDER -
    @Override
    public void deleteOrder(Integer orderId) {
        OrderHeader order = getOrderById(orderId);
        orderHeaderRepository.delete(order);
    }

    // -- ADD ORDER ITEM 
    @Override
    public OrderItem addOrderItem(Integer orderId, OrderItem orderItem) {

        OrderHeader order = getOrderById(orderId);

        Product product = productRepository.findById(
                orderItem.getProduct().getProductId()
        ).orElseThrow(() -> new EntityNotFoundException("Product not found"));

        orderItem.setOrderHeader(order);
        orderItem.setProduct(product);

        return orderItemRepository.save(orderItem);
    }

    // -- UPDATE ORDER ITEM -
    @Override
    public OrderItem updateOrderItem(
            Integer orderId,
            Integer orderItemSeqId,
            OrderItem orderItem) {

        getOrderById(orderId);

        OrderItem existingItem = orderItemRepository.findById(orderItemSeqId)
                .orElseThrow(() -> new EntityNotFoundException("Order item not found"));

        existingItem.setQuantity(orderItem.getQuantity());
        existingItem.setStatus(orderItem.getStatus());

        return orderItemRepository.save(existingItem);
    }

    // -- DELETE ORDER ITEM ---
    @Override
    public void deleteOrderItem(Integer orderId, Integer orderItemSeqId) {

        getOrderById(orderId);

        OrderItem item = orderItemRepository.findById(orderItemSeqId)
                .orElseThrow(() -> new EntityNotFoundException("Order item not found"));

        orderItemRepository.delete(item);
    }
}

