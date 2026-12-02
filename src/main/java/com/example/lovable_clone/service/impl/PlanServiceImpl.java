package com.example.lovable_clone.service.impl;

import com.example.lovable_clone.dto.subscription.PlanResponse;
import com.example.lovable_clone.service.PlanService;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PlanServiceImpl implements PlanService {
    @Override
    public List<PlanResponse> getAllActivePlans() {
        return List.of();
    }
}
