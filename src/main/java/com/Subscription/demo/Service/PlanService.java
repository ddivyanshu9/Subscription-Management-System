package com.Subscription.demo.Service;

import com.Subscription.demo.Models.Plan;
import com.Subscription.demo.Models.Platform;
import com.Subscription.demo.Repository.PlanRepository;
import com.Subscription.demo.Repository.PlatformRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanService {

    @Autowired
    private PlanRepository planRepository;

    @Autowired
    private PlatformRepository platformRepository;

    public List<Plan> getAllPlans() {
        return planRepository.findAll();
    }

    // Create a plan and link it to a specific Platform ID
    public Plan createPlan(Long platformId, Plan plan) {
        Platform platform = platformRepository.findById(platformId)
                .orElseThrow(() -> new RuntimeException("Platform not found with id: " + platformId));

        plan.setPlatform(platform);
        return planRepository.save(plan);
    }

    public Plan updatePlan(Long id, Plan details) {
        return planRepository.findById(id).map(existing -> {
            existing.setName(details.getName());
            existing.setPrice(details.getPrice());
            existing.setValidityInDays(details.getValidityInDays());
            return planRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Plan not found"));
    }

    public void deletePlan(Long id) {
        planRepository.deleteById(id);
    }
}
