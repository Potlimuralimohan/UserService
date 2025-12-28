package com.example.UserServicenov24.Services;

import com.example.UserServicenov24.Models.Token;
import com.example.UserServicenov24.Models.User;
import com.example.UserServicenov24.Repos.TokenRepo;
import com.example.UserServicenov24.Repos.UserRepo;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class UserService {
    private UserRepo userRepo;
    private BCryptPasswordEncoder bCryptPasswordEncoder;
    private TokenRepo tokenRepo;

    //Constructor injection.
    public UserService(UserRepo userRepo, BCryptPasswordEncoder bCryptPasswordEncoder, TokenRepo tokenRepo) {
        this.userRepo = userRepo;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.tokenRepo = tokenRepo;
    }

    public User signUp(String name, String email, String password) {

        //Add validation
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setHashedPassword(bCryptPasswordEncoder.encode(password));

        return userRepo.save(user);
    }

    public Token login(String email, String password) {
        Optional<User> optionalUser=userRepo.findByEmail(email);
        if(optionalUser.isEmpty()){
            throw new UsernameNotFoundException("User with Email "+email+" not found");
        }
        User user=optionalUser.get();

        if(!bCryptPasswordEncoder.matches(password,user.getHashedPassword())){
            throw new UsernameNotFoundException("User Email and Password do not match");
        }
        Token token = generateToken(user);
        return tokenRepo.save(token);
    }

    private Token generateToken(User user) {
        Token token = new Token();
        token.setValue(RandomStringUtils.randomAlphanumeric(10));
        token.setExpiryAt(System.currentTimeMillis()+360000);
        token.setUser(user);
        return token;
    }

    public User validateToken(String token) {
        /*
        A token is valid if
        1.token exist in db
        2.Token has not expired
        3.Token has not marked as deleted

         */
        Optional<Token> tokenResult=tokenRepo.findByValueAndDeletedAndExpiryAtGreaterThan(
                token,false,System.currentTimeMillis());

        if(tokenResult.isEmpty()){
            return null;
        }
        return tokenResult.get().getUser();
    }
}
