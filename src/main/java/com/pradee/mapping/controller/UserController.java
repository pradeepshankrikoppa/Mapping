
package com.pradee.mapping.controller;

import com.pradee.mapping.bean.UserDetails;
import com.pradee.mapping.service.UserDetailservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value="/api")
public class UserController {

    @Autowired
    UserDetailservice userDetailservice;

    @PostMapping(path="/user")
    public UserDetails insertUser(@RequestBody UserDetails userDetails){
        return userDetailservice.saveUser(userDetails);
    }

    public UserDetails updateUser(@PathVariable Long id, @RequestBody UserDetails userdetails){
        return userDetailservice.updateUser(id,userdetails);
    }
/*
    public UserDetailsDTO fetchUser(@PathVariable Long id){
        UserDetails output=userdetailservice.findByID(id);
        System.out.println("going to map user DTO");
        UserDetailsDTO userdto= output.mapUserDetailsToUserDTO();
        return userdto;

    }
    */

}

