package com.subscription.membership.controller;
import com.subscription.membership.entity.Plan;
import com.subscription.membership.repository.PlanRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/plans")
@CrossOrigin(origins="*")
public class PlanController {

 @Autowired
 private PlanRepository planRepo;


 @GetMapping
 public List<Plan> getAllPlans(){

  return planRepo.findAll();

 }


 @PostMapping
 public Plan createPlan(@RequestBody Plan plan){

  return planRepo.save(plan);

 }

 @PutMapping("/{id}")
 public Plan updatePlan(
   @PathVariable Long id,
   @RequestBody Plan plan
 ){

  plan.setId(id);

  return planRepo.save(plan);

 }


 @DeleteMapping("/{id}")
 public String deletePlan(@PathVariable Long id){

  planRepo.deleteById(id);

  return "Plan deleted";

 }

}