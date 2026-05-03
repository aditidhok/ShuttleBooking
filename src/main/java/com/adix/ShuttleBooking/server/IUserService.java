package com.adix.ShuttleBooking.server;

import com.adix.ShuttleBooking.model.User;
import com.adix.ShuttleBooking.repository.IUserRepo;

public interface IUserService {
    public User createUser(User u);
}
