package com.pathology.entity;

import com.pathology.entity.base.BaseEntity;
import jakarta.persistence.*;
import org.hibernate.annotations.DynamicUpdate;

@Entity
@DynamicUpdate
@Table(name = "test_order")
public class TestOrder extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String orderNumber;

    @Column(nullable = false)
    private String patientName;

    private String phone;

    @Column(nullable = false)
    private Long testMasterId;

    private Long orderDate;

    @Column(nullable = false)
    private String status = "PENDING";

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
}
