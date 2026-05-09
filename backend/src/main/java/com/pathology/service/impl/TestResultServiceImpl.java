package com.pathology.service.impl;

import com.pathology.entity.TestResult;
import com.pathology.repository.TestOrderRepository;
import com.pathology.repository.TestResultRepository;
import com.pathology.rest.TestResultRest;
import com.pathology.restops.TestResultRestOps;
import com.pathology.service.TestResultService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TestResultServiceImpl implements TestResultService {

    private static final Logger log = LoggerFactory.getLogger(TestResultServiceImpl.class);

    private final TestResultRepository testResultRepository;
    private final TestOrderRepository testOrderRepository;
    private final TestResultRestOps testResultRestOps;

    public TestResultServiceImpl(TestResultRepository testResultRepository,
                                 TestOrderRepository testOrderRepository,
                                 TestResultRestOps testResultRestOps) {
        this.testResultRepository = testResultRepository;
        this.testOrderRepository = testOrderRepository;
        this.testResultRestOps = testResultRestOps;
    }

    @Override
    @Transactional
    public TestResult create(TestResultRest createRequest) {
        log.info("[create] Creating result for orderId={}", createRequest.getTestOrderId());

        testOrderRepository.findById(createRequest.getTestOrderId())
                .orElseThrow(() -> new RuntimeException("TestOrder not found with id: " + createRequest.getTestOrderId()));

        TestResult entity = testResultRestOps.toEntity(createRequest);
        TestResult saved = testResultRepository.save(entity);
        log.info("[create] TestResult created, id={}", saved.getId());
        return saved;
    }

    @Override
    @Transactional
    public TestResult markCompleted(Long id) {
        log.info("[markCompleted] Marking result completed, id={}", id);
        TestResult entity = testResultRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TestResult not found with id: " + id));
        entity.setStatus("COMPLETED");
        entity.setCompletedTime(System.currentTimeMillis());

        testOrderRepository.findById(entity.getTestOrderId()).ifPresent(order -> {
            order.setStatus("COMPLETED");
            testOrderRepository.save(order);
        });

        return testResultRepository.save(entity);
    }

    @Override
    public List<TestResult> getByOrderId(Long orderId) {
        return testResultRepository.findByTestOrderIdAndStatus(orderId, "PENDING");
    }

    @Override
    public List<TestResult> getCompletedByOrderId(Long orderId) {
        return testResultRepository.findByTestOrderIdAndStatus(orderId, "COMPLETED");
    }
}
