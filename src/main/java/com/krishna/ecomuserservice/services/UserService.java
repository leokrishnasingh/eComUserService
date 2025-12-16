package com.krishna.ecomuserservice.services;

import com.krishna.ecomuserservice.models.User;

public interface UserService {
    String signup(User user);
    String login(String email, String password);

    User validate(String token);
}
