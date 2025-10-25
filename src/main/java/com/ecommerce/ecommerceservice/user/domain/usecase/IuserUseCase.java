package com.ecommerce.ecommerceservice.user.domain.usecase;

import com.ecommerce.ecommerceservice.user.domain.model.User;

import java.util.Optional;

public interface IuserUseCase {
    User save(User user);


    Optional<User> findByEmail(String email);
}
