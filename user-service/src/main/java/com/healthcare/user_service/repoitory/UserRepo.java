package com.healthcare.user_service.repoitory;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.healthcare.user_service.model.User;

@Repository
public interface UserRepo extends JpaRepository<User, Long>{

	Optional<User> findByUserName(String userName);

}
