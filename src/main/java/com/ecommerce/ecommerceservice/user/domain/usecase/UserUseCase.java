package com.ecommerce.ecommerceservice.user.domain.usecase;

import com.ecommerce.ecommerceservice.user.domain.model.User;
import com.ecommerce.ecommerceservice.user.domain.model.gateway.UserRepository;
import com.ecommerce.ecommerceservice.user.infraestructure.adapter.mysqldb.repository.UserRepositoryJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserUseCase implements IuserUseCase{

    private final UserRepository userRepository;

    //private final PasswordEncoderRepository passwordEncoder;

    @Override
    public User save(User user) {
        return userRepository.register(user);    }

    @Override
    public Optional<User> findByEmail(String email) {
        return Optional.empty();
    }
}
