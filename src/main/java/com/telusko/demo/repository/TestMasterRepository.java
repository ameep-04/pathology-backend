package com.telusko.demo.repository;

import com.telusko.demo.entity.TestMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TestMasterRepository extends JpaRepository<TestMaster, Long> {
    List<TestMaster> findByNameContainingIgnoreCase(String name);
}
