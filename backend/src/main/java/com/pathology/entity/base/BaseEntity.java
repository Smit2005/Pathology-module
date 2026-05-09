package com.pathology.entity.base;

import jakarta.persistence.*;
import org.hibernate.annotations.DynamicUpdate;

@MappedSuperclass
@DynamicUpdate
public class BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long createdTime;
    private Long updatedTime;

    @PrePersist
    protected void onCreate() {
        long now = System.currentTimeMillis();
        this.createdTime = now;
        this.updatedTime = now;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedTime = System.currentTimeMillis();
    }

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getCreatedTime() { return createdTime; }
    public void setCreatedTime(Long createdTime) { this.createdTime = createdTime; }
    public Long getUpdatedTime() { return updatedTime; }
    public void setUpdatedTime(Long updatedTime) { this.updatedTime = updatedTime; }
}
