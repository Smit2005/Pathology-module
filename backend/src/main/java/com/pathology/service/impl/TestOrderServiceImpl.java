package com.pathology.service.impl;

import com.pathology.entity.TestOrder;
import com.pathology.repository.TestMasterRepository;
import com.pathology.repository.TestOrderRepository;
import com.pathology.rest.TestOrderRest;
import com.pathology.restops.TestOrderRestOps;
import com.pathology.service.TestOrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;

@Service
public class TestOrderServiceImpl implements TestOrderService {

    private static final Logger log = LoggerFactory.getLogger(TestOrderServiceImpl.class);

    private final TestOrderRepository testOrderRepository;
    private final TestMasterRepository testMasterRepository;
    private final TestOrderRestOps testOrderRestOps;

    public TestOrderServiceImpl(TestOrderRepository testOrderRepository,
                                TestMasterRepository testMasterRepository,
                                TestOrderRestOps testOrderRestOps) {
        this.testOrderRepository = testOrderRepository;
        this.testMasterRepository = testMasterRepository;
        this.testOrderRestOps = testOrderRestOps;
    }

    @Override
    @Transactional
    public TestOrder create(TestOrderRest createRequest) {
        log.info("[create] Creating test order for patient={}", createRequest.getPatientName());

        testMasterRepository.findById(createRequest.getTestMasterId())
                .orElseThrow(() -> new RuntimeException("TestMaster not found with id: " + createRequest.getTestMasterId()));

        TestOrder entity = testOrderRestOps.toEntity(createRequest);
        entity.setOrderNumber(generateOrderNumber());
        TestOrder saved = testOrderRepository.save(entity);
        log.info("[create] Test order created, id={}, orderNumber={}", saved.getId(), saved.getOrderNumber());
        return saved;
    }

    @Override
    public TestOrder getById(Long id) {
        return testOrderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TestOrder not found with id: " + id));
    }

    @Override
    public List<TestOrder> getAll() {
        return testOrderRepository.findAll();
    }

    @Override
    public List<TestOrder> getTodayOrders() {
        LocalDate today = LocalDate.now(ZoneOffset.UTC);
        long startOfDay = today.atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli();
        long endOfDay = today.plusDays(1).atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli();
        return testOrderRepository.findTodayOrders(startOfDay, endOfDay);
    }

    private String generateOrderNumber() {
        return "LAB-" + System.currentTimeMillis() + "-" + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
    }
}
