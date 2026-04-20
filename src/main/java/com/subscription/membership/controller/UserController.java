package com.subscription.membership.controller;
import com.subscription.membership.entity.Plan;
import com.subscription.membership.repository.PlanRepository;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.subscription.membership.entity.User;
import com.subscription.membership.repository.UserRepository;


@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserRepository userRepo;

    // SIGNUP
    @PostMapping("/signup")
    public User signup(@RequestBody User user){
        return userRepo.save(user);
    }

    // LOGIN
    @PostMapping("/login")
    public Map<String,Object> login(@RequestBody User user){

     User existingUser = userRepo.findByEmail(user.getEmail());

     Map<String,Object> response = new HashMap<>();

     if(existingUser != null &&
        existingUser.getPassword().equals(user.getPassword())){

      response.put("message","Login successful");
      response.put("userId",
              existingUser.getId()); 

      response.put("name",
              existingUser.getName());

     }
     else{

      response.put("message","Invalid email or password");

     }

     return response;
    }
    @PutMapping("/users/{userId}/plan/{planId}")

    public String changePlan(
            @PathVariable Long userId,
            @PathVariable Long planId){

        User user =
                userRepo.findById(userId).orElse(null);

        Plan plan =
                planRepo.findById(planId).orElse(null);

        if(user == null || plan == null){

            return "User or Plan not found";

        }

        user.setPlan(plan);

        userRepo.save(user);

        return "Plan updated successfully";

    }


    // GET USER WITH PLAN DETAILS

    @GetMapping("/users/{userId}")

    public User getUser(
            @PathVariable Long userId){

        return userRepo.findById(userId).orElse(null);

    }
    @Autowired
    private PlanRepository planRepo;
}