package com.pathology.service;

import com.pathology.entity.TestOrder;
import com.pathology.rest.TestOrderRest;

import java.util.List;

public interface TestOrderService {

    TestOrder create(TestOrderRest createRequest);

    TestOrder getById(Long id);

    List<TestOrder> getAll();

    List<TestOrder> getTodayOrders();
}
