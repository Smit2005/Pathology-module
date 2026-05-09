package com.pathology.restops;

import com.pathology.entity.TestMaster;
import com.pathology.rest.TestMasterRest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class TestMasterRestOps {

    public TestMasterRest toGetResponse(TestMaster entity) {
        TestMasterRest rest = new TestMasterRest();
        rest.setId(entity.getId());
        rest.setName(entity.getName());
        rest.setCode(entity.getCode());
        rest.setSampleType(entity.getSampleType());
        rest.setNormalRange(entity.getNormalRange());
        rest.setPrice(entity.getPrice());
        rest.setActive(entity.getActive());
        rest.setCreatedTime(entity.getCreatedTime());
        rest.setUpdatedTime(entity.getUpdatedTime());
        return rest;
    }

    public List<TestMasterRest> toListResponse(List<TestMaster> entities) {
        return entities.stream().map(this::toGetResponse).collect(Collectors.toList());
    }

    public TestMaster toEntity(TestMasterRest rest) {
        TestMaster entity = new TestMaster();
        entity.setName(rest.getName());
        entity.setCode(rest.getCode());
        entity.setSampleType(rest.getSampleType());
        entity.setNormalRange(rest.getNormalRange());
        entity.setPrice(rest.getPrice());
        return entity;
    }
}
