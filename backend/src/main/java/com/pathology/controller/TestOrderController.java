package com.pathology.controller;

import com.fasterxml.jackson.annotation.JsonView;
import com.pathology.controller.base.BaseController;
import com.pathology.entity.TestOrder;
import com.pathology.rest.TestOrderRest;
import com.pathology.rest.base.FJV;
import com.pathology.restops.TestOrderRestOps;
import com.pathology.service.TestOrderService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/test-order")
@CrossOrigin(origins = "*")
public class TestOrderController extends BaseController {

    private final TestOrderService testOrderService;
    private final TestOrderRestOps testOrderRestOps;

    public TestOrderController(TestOrderService testOrderService,
                               TestOrderRestOps testOrderRestOps) {
        this.testOrderService = testOrderService;
        this.testOrderRestOps = testOrderRestOps;
    }

    @JsonView(FJV.GRes.class)
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public TestOrderRest createTestOrder(
            @JsonView(FJV.CReq.class) @Valid @RequestBody TestOrderRest createRequest) {
        controllerLogger.info("[createTestOrder] Request received, patient={}", createRequest.getPatientName());
        TestOrder testOrder = testOrderService.create(createRequest);
        return testOrderRestOps.toGetResponse(testOrder);
    }

    @JsonView(FJV.GRes.class)
    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public TestOrderRest getTestOrderById(@PathVariable("id") Long id) {
        controllerLogger.info("[getTestOrderById] Request received, id={}", id);
        return testOrderRestOps.toGetResponse(testOrderService.getById(id));
    }

    @JsonView(FJV.GRes.class)
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<TestOrderRest> getAllTestOrders() {
        controllerLogger.info("[getAllTestOrders] Request received");
        return testOrderRestOps.toListResponse(testOrderService.getAll());
    }

    @JsonView(FJV.GRes.class)
    @GetMapping(value = "/today", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<TestOrderRest> getTodayOrders() {
        controllerLogger.info("[getTodayOrders] Request received");
        return testOrderRestOps.toListResponse(testOrderService.getTodayOrders());
    }
}
