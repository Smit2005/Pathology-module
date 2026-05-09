package com.pathology.service;

import com.pathology.entity.TestResult;
import com.pathology.rest.TestResultRest;

import java.util.List;

public interface TestResultService {

    TestResult create(TestResultRest createRequest);

    TestResult markCompleted(Long id);

    List<TestResult> getByOrderId(Long orderId);

    List<TestResult> getCompletedByOrderId(Long orderId);
}
