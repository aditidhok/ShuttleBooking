package com.adix.ShuttleBooking.server;

import com.adix.ShuttleBooking.model.User;
import com.adix.ShuttleBooking.repository.IUserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements IUserService{

    @Autowired
    public IUserRepo repo;
    @Override
    public User createUser(User u){
        return repo.save(u);
    }

    @Override
    public List<User> fetchUser() {
        return repo.findAll();
    }

}
