package com.krishna.ecomuserservice.services;

import com.krishna.ecomuserservice.exceptions.EmailAlreadyExist;
import com.krishna.ecomuserservice.exceptions.InvalidUser;
import com.krishna.ecomuserservice.exceptions.TokenExpired;
import com.krishna.ecomuserservice.models.Role;
import com.krishna.ecomuserservice.models.User;
import com.krishna.ecomuserservice.repository.RoleRepository;
import com.krishna.ecomuserservice.repository.UserRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Optional;

@Service("userService")
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private static final long EXPIRATION_MILLIS = 3600_000;
    private final SecretKey secretKey;

    public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository, BCryptPasswordEncoder bCryptPasswordEncoder, SecretKey secretKey) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.secretKey = secretKey;
    }

    @Override
    public String signup(User user) {
        // check if the email already exist in the database or not
        Optional<User> optionalUser = userRepository.findUserByEmail(user.getEmail());
        if(optionalUser.isPresent()) {
            throw new EmailAlreadyExist("email is already in use, try with a new one");
        }
        String encryotedPassword = bCryptPasswordEncoder.encode(user.getPassword());
        user.setPassword(encryotedPassword);
        userRepository.save(user);
        return "signUp success";
    }

    @Override
    public String login(String email, String password) {

        // first check if the username exist if not
        Optional<User> optionalUser = userRepository.findUserByEmail(email);
        if(optionalUser.isEmpty()) {
            throw new InvalidUser("Invalid email");
        }

        // match the password
        User user = optionalUser.get();
        boolean isPasswordCorrect = bCryptPasswordEncoder.matches(password, user.getPassword());

        // if password is correct then create a new token for the user
        if(!isPasswordCorrect) {
            throw new InvalidUser("Invalid password");
        }

        // creating a new JWT token
        long nowMillies = System.currentTimeMillis();
        Date now = new Date(nowMillies);
        Date exp = new Date(nowMillies + EXPIRATION_MILLIS);


        String token = Jwts.builder()
                .setSubject(user.getFirstName()+" "+user.getLastName())
                .setIssuedAt(now)
                .setExpiration(exp)
                .claim("roles", user.getRoles())
                .claim("email", user.getEmail())
                .signWith(secretKey)
                .compact();

        return token;
    }

    @Override
    public User validate(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();

        if(claims.getExpiration().before(new Date())){
            throw new TokenExpired("expired token");
        }
        String mail = claims.get("email",String.class);
        return userRepository.findUserByEmail(mail).get();
    }
}
