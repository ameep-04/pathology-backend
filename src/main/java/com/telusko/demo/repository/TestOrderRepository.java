package com.telusko.demo.repository;

import com.telusko.demo.entity.TestOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface TestOrderRepository extends JpaRepository<TestOrder, Long> {
    // This allows the Controller to filter by today's date
    List<TestOrder> findByOrderDate(LocalDate date);
}