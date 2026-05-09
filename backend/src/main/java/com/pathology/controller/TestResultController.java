package com.pathology.controller;

import com.fasterxml.jackson.annotation.JsonView;
import com.pathology.controller.base.BaseController;
import com.pathology.entity.TestResult;
import com.pathology.rest.TestResultRest;
import com.pathology.rest.base.FJV;
import com.pathology.restops.TestResultRestOps;
import com.pathology.service.TestResultService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/test-result")
@CrossOrigin(origins = "*")
public class TestResultController extends BaseController {

    private final TestResultService testResultService;
    private final TestResultRestOps testResultRestOps;

    public TestResultController(TestResultService testResultService,
                                TestResultRestOps testResultRestOps) {
        this.testResultService = testResultService;
        this.testResultRestOps = testResultRestOps;
    }

    @JsonView(FJV.GRes.class)
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public TestResultRest createTestResult(
            @JsonView(FJV.CReq.class) @Valid @RequestBody TestResultRest createRequest) {
        controllerLogger.info("[createTestResult] Request received, orderId={}", createRequest.getTestOrderId());
        TestResult testResult = testResultService.create(createRequest);
        return testResultRestOps.toGetResponse(testResult);
    }

    @JsonView(FJV.GRes.class)
    @PatchMapping(value = "/{id}/complete", produces = MediaType.APPLICATION_JSON_VALUE)
    public TestResultRest markCompleted(@PathVariable("id") Long id) {
        controllerLogger.info("[markCompleted] Request received, id={}", id);
        TestResult testResult = testResultService.markCompleted(id);
        return testResultRestOps.toGetResponse(testResult);
    }

    @JsonView(FJV.GRes.class)
    @GetMapping(value = "/order/{orderId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<TestResultRest> getByOrderId(@PathVariable("orderId") Long orderId) {
        controllerLogger.info("[getByOrderId] Request received, orderId={}", orderId);
        return testResultRestOps.toListResponse(testResultService.getByOrderId(orderId));
    }

    @JsonView(FJV.GRes.class)
    @GetMapping(value = "/order/{orderId}/completed", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<TestResultRest> getCompletedByOrderId(@PathVariable("orderId") Long orderId) {
        controllerLogger.info("[getCompletedByOrderId] Request received, orderId={}", orderId);
        return testResultRestOps.toListResponse(testResultService.getCompletedByOrderId(orderId));
    }
}
