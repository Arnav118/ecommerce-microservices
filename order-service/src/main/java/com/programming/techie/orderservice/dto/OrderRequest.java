package com.programming.techie.orderservice.dto;

import com.programming.techie.orderservice.model.OrderLineItems;
import java.util.List;

public class OrderRequest {
    private List<OrderLineItems> orderLineItemsList;

    public OrderRequest() {}

    public List<OrderLineItems> getOrderLineItemsList() { return orderLineItemsList; }
    public void setOrderLineItemsList(List<OrderLineItems> orderLineItemsList) {
        this.orderLineItemsList = orderLineItemsList;
    }
}