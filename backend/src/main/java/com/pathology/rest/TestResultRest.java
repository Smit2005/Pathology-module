package com.pathology.rest;

import com.fasterxml.jackson.annotation.JsonView;
import com.pathology.rest.base.BaseRest;
import com.pathology.rest.base.FJV;
import jakarta.validation.constraints.NotNull;

public class TestResultRest extends BaseRest {

    @NotNull
    @JsonView({FJV.CReq.class, FJV.UReq.class, FJV.GRes.class})
    private Long testOrderId;

    @JsonView({FJV.CReq.class, FJV.UReq.class, FJV.GRes.class})
    private String resultValue;

    @JsonView({FJV.CReq.class, FJV.UReq.class, FJV.GRes.class})
    private String technicianNotes;

    @JsonView(FJV.GRes.class)
    private String status;

    @JsonView(FJV.GRes.class)
    private Long completedTime;

    // getters and setters
    public Long getTestOrderId() { return testOrderId; }
    public void setTestOrderId(Long testOrderId) { this.testOrderId = testOrderId; }
    public String getResultValue() { return resultValue; }
    public void setResultValue(String resultValue) { this.resultValue = resultValue; }
    public String getTechnicianNotes() { return technicianNotes; }
    public void setTechnicianNotes(String technicianNotes) { this.technicianNotes = technicianNotes; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Long getCompletedTime() { return completedTime; }
    public void setCompletedTime(Long completedTime) { this.completedTime = completedTime; }
}
