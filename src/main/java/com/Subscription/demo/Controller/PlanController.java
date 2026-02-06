package com.Subscription.demo.Controller;

import com.Subscription.demo.Models.Plan;
import com.Subscription.demo.Service.PlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plans")
public class PlanController {

    @Autowired
    private PlanService planService;

    @GetMapping
    public List<Plan> getAllPlans() {
        return planService.getAllPlans();
    }

    // Example: POST /api/plans/platform/1
    @PostMapping("/platform/{platformId}")
    public Plan createPlan(@PathVariable Long platformId, @RequestBody Plan plan) {
        return planService.createPlan(platformId, plan);
    }

    @PutMapping("/{id}")
    public Plan updatePlan(@PathVariable Long id, @RequestBody Plan plan) {
        return planService.updatePlan(id, plan);
    }

    @DeleteMapping("/{id}")
    public void deletePlan(@PathVariable Long id) {
        planService.deletePlan(id);
    }
}