package com.pradee.mapping.service;

import com.pradee.mapping.Repository.UserDetailsRepository;
import com.pradee.mapping.bean.UserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserDetailservice {

    @Autowired
    UserDetailsRepository userDetailsRepository;

    public UserDetails saveUser(UserDetails user){
        return userDetailsRepository.save(user);
    }

    public UserDetails updateUser(Long id,UserDetails user){
       Optional<UserDetails> existinguser= userDetailsRepository.findById(id);
       if(existinguser.isPresent()){
           return userDetailsRepository.save(user);
       }
       return null;
    }

}
