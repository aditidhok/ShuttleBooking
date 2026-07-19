package com.adix.ShuttleBooking.security;

import com.adix.ShuttleBooking.model.User;
import com.adix.ShuttleBooking.model.UserPrincipal;
import com.adix.ShuttleBooking.repository.IUserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class UserDetailService implements UserDetailsService {

    @Autowired
    private IUserRepo repo;
    @Override
    public UserDetails loadUserByUsername(String firstName) throws UsernameNotFoundException {
        User user=repo.findByfirstName(firstName);
        if(user==null){
            throw new UsernameNotFoundException("user not found");
        }

        return new UserPrincipal(user);
    }
}
