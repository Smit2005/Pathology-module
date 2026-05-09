package com.pathology.service.impl;

import com.pathology.entity.TestMaster;
import com.pathology.repository.TestMasterRepository;
import com.pathology.rest.TestMasterRest;
import com.pathology.restops.TestMasterRestOps;
import com.pathology.service.TestMasterService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TestMasterServiceImpl implements TestMasterService {

    private static final Logger log = LoggerFactory.getLogger(TestMasterServiceImpl.class);

    private final TestMasterRepository testMasterRepository;
    private final TestMasterRestOps testMasterRestOps;

    public TestMasterServiceImpl(TestMasterRepository testMasterRepository,
                                 TestMasterRestOps testMasterRestOps) {
        this.testMasterRepository = testMasterRepository;
        this.testMasterRestOps = testMasterRestOps;
    }

    @Override
    @Transactional
    public TestMaster create(TestMasterRest createRequest) {
        log.info("[create] Creating test master with code={}", createRequest.getCode());
        if (testMasterRepository.existsByCode(createRequest.getCode())) {
            throw new IllegalArgumentException("Test with code " + createRequest.getCode() + " already exists");
        }
        TestMaster entity = testMasterRestOps.toEntity(createRequest);
        TestMaster saved = testMasterRepository.save(entity);
        log.info("[create] Test master created successfully, id={}", saved.getId());
        return saved;
    }

    @Override
    @Transactional
    public TestMaster update(Long id, TestMasterRest updateRequest) {
        log.info("[update] Updating test master id={}", id);
        TestMaster entity = getById(id);
        if (updateRequest.getName() != null) entity.setName(updateRequest.getName());
        if (updateRequest.getSampleType() != null) entity.setSampleType(updateRequest.getSampleType());
        if (updateRequest.getNormalRange() != null) entity.setNormalRange(updateRequest.getNormalRange());
        if (updateRequest.getPrice() != null) entity.setPrice(updateRequest.getPrice());
        return testMasterRepository.save(entity);
    }

    @Override
    public TestMaster getById(Long id) {
        return testMasterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TestMaster not found with id: " + id));
    }

    @Override
    public List<TestMaster> getAll() {
        return testMasterRepository.findByActiveTrue();
    }

    @Override
    public List<TestMaster> searchByName(String name) {
        return testMasterRepository.searchByName(name);
    }

    @Override
    @Transactional
    public boolean deleteById(Long id) {
        TestMaster entity = getById(id);
        entity.setActive(false);
        testMasterRepository.save(entity);
        log.info("[deleteById] TestMaster soft-deleted, id={}", id);
        return true;
    }
}
