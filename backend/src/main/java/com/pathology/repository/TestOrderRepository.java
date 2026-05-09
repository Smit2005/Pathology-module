package com.pathology.repository;

import com.pathology.entity.TestOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestOrderRepository extends JpaRepository<TestOrder, Long> {

    @Query("SELECT o FROM TestOrder o WHERE o.orderDate >= :startOfDay AND o.orderDate < :endOfDay ORDER BY o.createdTime DESC")
    List<TestOrder> findTodayOrders(@Param("startOfDay") Long startOfDay, @Param("endOfDay") Long endOfDay);
}
