package com.app.service.impl;

import com.app.entity.SubscriptionPlan;
import com.app.entity.User;
import com.app.mapper.SubscriptionPlanMapper;
import com.app.payload.dto.SubscriptionPlanDTO;
import com.app.repository.SubscriptionPlanRepository;
import com.app.service.SubscriptionPlanService;
import com.app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SubscriptionPlanServiceImpl implements SubscriptionPlanService {

    private final SubscriptionPlanRepository subscriptionPlanRepository;
    private final SubscriptionPlanMapper subscriptionPlanMapper;

    private final UserService userService;

    @Override
    public SubscriptionPlanDTO createSubscriptionPlan(SubscriptionPlanDTO planDTO) throws Exception {
        if (subscriptionPlanRepository.existsByPlanCode(planDTO.getPlanCode())) {
            throw new Exception("Plan code already exists");
        }

        SubscriptionPlan plan = subscriptionPlanMapper.toEntity(planDTO);
        User currentUser = userService.getCurrentUser();
        plan.setCreatedBy(currentUser.getFullName());
        plan.setUpdatedBy(currentUser.getFullName());
        SubscriptionPlan savedPlan = subscriptionPlanRepository.save(plan);

        return subscriptionPlanMapper.toDTO(savedPlan);
    }

    @Override
    public SubscriptionPlanDTO updateSubscriptionPlan(Long planId, SubscriptionPlanDTO planDTO) throws Exception {
        SubscriptionPlan existingPlan = subscriptionPlanRepository.findById(planId).orElseThrow(
                () -> new Exception("Plan not found!")
        );
        subscriptionPlanMapper.updateEntity(existingPlan, planDTO);
        User currentUser = userService.getCurrentUser();
        existingPlan.setUpdatedBy(currentUser.getFullName());
        SubscriptionPlan updatedPlan = subscriptionPlanRepository.save(existingPlan);

        return subscriptionPlanMapper.toDTO(updatedPlan);
    }

    @Override
    public void deleteSubscriptionPlan(Long planId) throws Exception {
        SubscriptionPlan existingPlan = subscriptionPlanRepository.findById(planId).orElseThrow(
                () -> new Exception("Plan not found!")
        );

        subscriptionPlanRepository.delete(existingPlan);
    }

    @Override
    public List<SubscriptionPlanDTO> getAllSubscriptionPlans() {
        List<SubscriptionPlan> subscriptionPlans = subscriptionPlanRepository.findAll();
        
        return subscriptionPlans.stream().map(
                subscriptionPlanMapper::toDTO
        ).collect(Collectors.toList());
    }
}
