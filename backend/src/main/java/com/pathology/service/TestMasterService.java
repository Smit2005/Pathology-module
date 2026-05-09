package com.pathology.service;

import com.pathology.entity.TestMaster;
import com.pathology.rest.TestMasterRest;

import java.util.List;

public interface TestMasterService {

    TestMaster create(TestMasterRest createRequest);

    TestMaster update(Long id, TestMasterRest updateRequest);

    TestMaster getById(Long id);

    List<TestMaster> getAll();

    List<TestMaster> searchByName(String name);

    boolean deleteById(Long id);
}
