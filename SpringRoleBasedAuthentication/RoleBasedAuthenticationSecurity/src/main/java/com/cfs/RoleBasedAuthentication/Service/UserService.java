package com.cfs.RoleBasedAuthentication.Service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @PreAuthorize("hasRole('USER')")
    public String getBalance(){
        return "Your Balance is 1000000";
    }

    @PreAuthorize("hasRole('ADMIN')")
    public String close(){
        return "Your account has been closed";
    }
}
