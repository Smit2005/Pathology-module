package com.pathology.controller;

import com.fasterxml.jackson.annotation.JsonView;
import com.pathology.controller.base.BaseController;
import com.pathology.entity.TestMaster;
import com.pathology.rest.TestMasterRest;
import com.pathology.rest.base.FJV;
import com.pathology.restops.TestMasterRestOps;
import com.pathology.service.TestMasterService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/test-master")
@CrossOrigin(origins = "*")
public class TestMasterController extends BaseController {

    private final TestMasterService testMasterService;
    private final TestMasterRestOps testMasterRestOps;

    public TestMasterController(TestMasterService testMasterService,
                                TestMasterRestOps testMasterRestOps) {
        this.testMasterService = testMasterService;
        this.testMasterRestOps = testMasterRestOps;
    }

    @JsonView(FJV.GRes.class)
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public TestMasterRest createTestMaster(
            @JsonView(FJV.CReq.class) @Valid @RequestBody TestMasterRest createRequest) {
        controllerLogger.info("[createTestMaster] Request received, code={}", createRequest.getCode());
        TestMaster testMaster = testMasterService.create(createRequest);
        return testMasterRestOps.toGetResponse(testMaster);
    }

    @JsonView(FJV.GRes.class)
    @PatchMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public TestMasterRest updateTestMaster(
            @PathVariable("id") Long id,
            @JsonView(FJV.UReq.class) @RequestBody TestMasterRest updateRequest) {
        controllerLogger.info("[updateTestMaster] Request received, id={}", id);
        TestMaster testMaster = testMasterService.update(id, updateRequest);
        return testMasterRestOps.toGetResponse(testMaster);
    }

    @JsonView(FJV.GRes.class)
    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public TestMasterRest getTestMasterById(@PathVariable("id") Long id) {
        controllerLogger.info("[getTestMasterById] Request received, id={}", id);
        return testMasterRestOps.toGetResponse(testMasterService.getById(id));
    }

    @JsonView(FJV.GRes.class)
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<TestMasterRest> getAllTestMasters(
            @RequestParam(value = "search", required = false) String search) {
        controllerLogger.info("[getAllTestMasters] Request received, search={}", search);
        List<TestMaster> results = (search != null && !search.isBlank())
                ? testMasterService.searchByName(search)
                : testMasterService.getAll();
        return testMasterRestOps.toListResponse(results);
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public boolean deleteTestMaster(@PathVariable("id") Long id) {
        controllerLogger.info("[deleteTestMaster] Request received, id={}", id);
        return testMasterService.deleteById(id);
    }
}
