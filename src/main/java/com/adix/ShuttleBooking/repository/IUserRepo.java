package com.adix.ShuttleBooking.repository;

import com.adix.ShuttleBooking.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IUserRepo extends JpaRepository<User, Long> {
    User findByfirstName(String firstName);

}
