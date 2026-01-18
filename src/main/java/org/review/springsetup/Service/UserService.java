package org.review.springsetup.Service;

import org.review.springsetup.Model.User;
import org.review.springsetup.Model.UserEvent;
import org.review.springsetup.Repository.UserRepository;
import org.review.springsetup.dto.UserDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class UserService {
    private final List<UserDto> users = new ArrayList<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    private UserRepository userRepository;
    private KafkaProducerService kafkaProducerService;

    UserService (UserRepository userRepository, KafkaProducerService kafkaProducerService){
        this.userRepository = userRepository;
        this.kafkaProducerService = kafkaProducerService;
    }



    public User createUser(UserDto request){
        User user = new User(request.getName(), request.getEmail());
        user = userRepository.save(user);

        // Publish event
        UserEvent event = new UserEvent();
        event.setUserId(user.getId());
        event.setAction("CREATED");
        event.setEmail(user.getEmail());
        kafkaProducerService.sendUserEvent(event);

        return user;
    }

    public List<User> getAllUser()
    {
        return userRepository.findAll();
    }
}

