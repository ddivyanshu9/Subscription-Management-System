package com.Subscription.demo.Repository;

import com.Subscription.demo.Models.Plan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlanRepository extends JpaRepository<Plan, Long> {
    // Custom query to find all plans for a specific platform
    List<Plan> findByPlatformId(Long platformId);
}
