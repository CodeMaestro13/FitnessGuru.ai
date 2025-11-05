package com.fitness.userservice.services;

import com.fitness.userservice.UserRepository;
import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponse;
import com.fitness.userservice.models.User;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {
    // auto wired repository here
    private final UserRepository repository;


    /// ///// register method /////////
    public UserResponse register(RegisterRequest request){
            // validation

        // object creation of user and setting data in request
        User user = new User();
            user.setEmail(request.getEmail());
            user.setPassword(request.getPassword());
            user.setFirstName(request.getFirstName());
            user.setLastName(request.getLastName());

        //   creation of saveUser variable of User type  and calling our repo save method for saving data
           User saveUser= repository.save(user);

        // UserResponse cha object creation krt ahe
        UserResponse userResponse = new UserResponse();
        // setting data in userResponse from saveUser for display
        userResponse.setId(saveUser.getId());
        userResponse.setEmail(saveUser.getEmail());
        userResponse.setPassword(saveUser.getPassword());
        userResponse.setFirstName(saveUser.getFirstName());
        userResponse.setLastName(saveUser.getLastName());
        userResponse.setCreatedAt(saveUser.getCreatedAt());
        userResponse.setUpdatedAt(saveUser.getUpdatedAt());

        return userResponse ;
    }


    /////// getuserprofile method //////
    public UserResponse getUserProfile(String userId){
        // validation if userid present then good else throw an exception
        User user = repository.findById(userId)
                .orElseThrow(()-> new RuntimeException("user not Found"));

        // object of UserResponse
        UserResponse userResponse = new UserResponse();

        // setting the data into userResponse object
        userResponse.setId(user.getId());
        userResponse.setPassword(user.getPassword());
        userResponse.setEmail(user.getEmail());
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setCreatedAt(user.getCreatedAt());
        userResponse.setUpdatedAt(user.getUpdatedAt());

        return userResponse;
    }

    public Boolean existByUserId(String userId) {
        // we will check db and look that from this userId user exist or not
        return repository.existsById(userId);
    }
}


