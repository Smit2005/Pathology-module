package com.pathology.repository;

import com.pathology.entity.TestMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestMasterRepository extends JpaRepository<TestMaster, Long> {

    List<TestMaster> findByActiveTrue();

    @Query("SELECT t FROM TestMaster t WHERE LOWER(t.name) LIKE LOWER(CONCAT('%', :name, '%')) AND t.active = true")
    List<TestMaster> searchByName(@Param("name") String name);

    boolean existsByCode(String code);
}
