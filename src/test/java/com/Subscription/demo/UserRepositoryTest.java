package com.Subscription.demo;
import org.junit.jupiter.api.Test;
import com.Subscription.demo.Models.Subscription;
import com.Subscription.demo.Models.User;
import com.Subscription.demo.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.hibernate.validator.internal.util.Contracts.assertNotNull;

@SpringBootTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void saveUser_shouldGenerateId() {

        List<Subscription> subs = new ArrayList<>();

        User user = new User(
                "Divyanshu2",
                "ddd@gmail",
                "12333",
                subs
        );

        User savedUser = userRepository.save(user);

        // verify
        assertNotNull(savedUser.getId());
        System.out.println("Generated ID: " + savedUser.getId());
    }
    @Test
    public void getAll(){
        List<User> user = userRepository.findAll();

        assertNotNull(user);

        System.out.println("Number of users are: "+ user.size());

        for(User x : user){
            System.out.println(x.getId()+ " " + x.getName() + " " + x.getEmail());
        }
    }
}
