package com.pathology.restops;

import com.pathology.entity.TestOrder;
import com.pathology.repository.TestMasterRepository;
import com.pathology.rest.TestOrderRest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class TestOrderRestOps {

    private final TestMasterRepository testMasterRepository;

    public TestOrderRestOps(TestMasterRepository testMasterRepository) {
        this.testMasterRepository = testMasterRepository;
    }

    public TestOrderRest toGetResponse(TestOrder entity) {
        TestOrderRest rest = new TestOrderRest();
        rest.setId(entity.getId());
        rest.setOrderNumber(entity.getOrderNumber());
        rest.setPatientName(entity.getPatientName());
        rest.setPhone(entity.getPhone());
        rest.setTestMasterId(entity.getTestMasterId());
        rest.setOrderDate(entity.getOrderDate());
        rest.setStatus(entity.getStatus());
        rest.setCreatedTime(entity.getCreatedTime());
        rest.setUpdatedTime(entity.getUpdatedTime());

        testMasterRepository.findById(entity.getTestMasterId()).ifPresent(tm -> rest.setTestName(tm.getName()));

        return rest;
    }

    public List<TestOrderRest> toListResponse(List<TestOrder> entities) {
        return entities.stream().map(this::toGetResponse).collect(Collectors.toList());
    }

    public TestOrder toEntity(TestOrderRest rest) {
        TestOrder entity = new TestOrder();
        entity.setPatientName(rest.getPatientName());
        entity.setPhone(rest.getPhone());
        entity.setTestMasterId(rest.getTestMasterId());
        entity.setOrderDate(rest.getOrderDate() != null ? rest.getOrderDate() : System.currentTimeMillis());
        return entity;
    }
}
