package com.adix.ShuttleBooking.server;

import com.adix.ShuttleBooking.model.User;
import com.adix.ShuttleBooking.repository.IUserRepo;

import java.util.List;

public interface IUserService {
    public User createUser(User u);
    public List<User> fetchUser();
}
