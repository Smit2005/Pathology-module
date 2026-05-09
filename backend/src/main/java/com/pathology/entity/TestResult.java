package com.pathology.entity;

import com.pathology.entity.base.BaseEntity;
import jakarta.persistence.*;
import org.hibernate.annotations.DynamicUpdate;

@Entity
@DynamicUpdate
@Table(name = "test_result")
public class TestResult extends BaseEntity {

    @Column(nullable = false)
    private Long testOrderId;

    @Column(columnDefinition = "TEXT")
    private String resultValue;

    @Column(columnDefinition = "TEXT")
    private String technicianNotes;

    @Column(nullable = false)
    private String status = "PENDING";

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
