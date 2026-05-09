package com.pathology.rest.base;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonView;

import java.io.Serializable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BaseRest implements Serializable {

    @JsonView(FJV.GRes.class)
    private Long id;

    @JsonView(FJV.GRes.class)
    private Long createdTime;

    @JsonView(FJV.GRes.class)
    private Long updatedTime;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getCreatedTime() { return createdTime; }
    public void setCreatedTime(Long createdTime) { this.createdTime = createdTime; }
    public Long getUpdatedTime() { return updatedTime; }
    public void setUpdatedTime(Long updatedTime) { this.updatedTime = updatedTime; }
}
