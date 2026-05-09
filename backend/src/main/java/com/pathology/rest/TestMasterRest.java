package com.pathology.rest;

import com.fasterxml.jackson.annotation.JsonView;
import com.pathology.rest.base.BaseRest;
import com.pathology.rest.base.FJV;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TestMasterRest extends BaseRest {

    @NotBlank
    @JsonView({FJV.CReq.class, FJV.UReq.class, FJV.GRes.class})
    private String name;

    @NotBlank
    @JsonView({FJV.CReq.class, FJV.UReq.class, FJV.GRes.class})
    private String code;

    @JsonView({FJV.CReq.class, FJV.UReq.class, FJV.GRes.class})
    private String sampleType;

    @JsonView({FJV.CReq.class, FJV.UReq.class, FJV.GRes.class})
    private String normalRange;

    @NotNull
    @JsonView({FJV.CReq.class, FJV.UReq.class, FJV.GRes.class})
    private Double price;

    @JsonView({FJV.GRes.class})
    private Boolean active;

    // getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getSampleType() { return sampleType; }
    public void setSampleType(String sampleType) { this.sampleType = sampleType; }
    public String getNormalRange() { return normalRange; }
    public void setNormalRange(String normalRange) { this.normalRange = normalRange; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}
