package com.pathology.rest;

import com.fasterxml.jackson.annotation.JsonView;
import com.pathology.rest.base.BaseRest;
import com.pathology.rest.base.FJV;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TestOrderRest extends BaseRest {

    @JsonView(FJV.GRes.class)
    private String orderNumber;

    @NotBlank
    @JsonView({FJV.CReq.class, FJV.UReq.class, FJV.GRes.class})
    private String patientName;

    @JsonView({FJV.CReq.class, FJV.UReq.class, FJV.GRes.class})
    private String phone;

    @NotNull
    @JsonView({FJV.CReq.class, FJV.UReq.class, FJV.GRes.class})
    private Long testMasterId;

    @JsonView({FJV.CReq.class, FJV.UReq.class, FJV.GRes.class})
    private Long orderDate;

    @JsonView(FJV.GRes.class)
    private String status;

    @JsonView(FJV.GRes.class)
    private String testName;

    // getters and setters
    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Long getTestMasterId() { return testMasterId; }
    public void setTestMasterId(Long testMasterId) { this.testMasterId = testMasterId; }
    public Long getOrderDate() { return orderDate; }
    public void setOrderDate(Long orderDate) { this.orderDate = orderDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getTestName() { return testName; }
    public void setTestName(String testName) { this.testName = testName; }
}
