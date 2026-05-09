package com.pathology.restops;

import com.pathology.entity.TestResult;
import com.pathology.rest.TestResultRest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class TestResultRestOps {

    public TestResultRest toGetResponse(TestResult entity) {
        TestResultRest rest = new TestResultRest();
        rest.setId(entity.getId());
        rest.setTestOrderId(entity.getTestOrderId());
        rest.setResultValue(entity.getResultValue());
        rest.setTechnicianNotes(entity.getTechnicianNotes());
        rest.setStatus(entity.getStatus());
        rest.setCompletedTime(entity.getCompletedTime());
        rest.setCreatedTime(entity.getCreatedTime());
        rest.setUpdatedTime(entity.getUpdatedTime());
        return rest;
    }

    public List<TestResultRest> toListResponse(List<TestResult> entities) {
        return entities.stream().map(this::toGetResponse).collect(Collectors.toList());
    }

    public TestResult toEntity(TestResultRest rest) {
        TestResult entity = new TestResult();
        entity.setTestOrderId(rest.getTestOrderId());
        entity.setResultValue(rest.getResultValue());
        entity.setTechnicianNotes(rest.getTechnicianNotes());
        return entity;
    }
}
