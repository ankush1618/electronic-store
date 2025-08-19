package com.anku.electronic.store.repository;

import com.anku.electronic.store.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,String> {


    //Custom Finder Methods
    Optional<User> findByEmail(String email);
    User findByEmailAndPassword(String email, String password);

    //Searching-- similar to Like query
    List<User> findByNameContaining(String keyword);

}
