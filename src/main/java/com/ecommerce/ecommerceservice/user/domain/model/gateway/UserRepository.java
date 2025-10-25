package com.ecommerce.ecommerceservice.user.domain.model.gateway;

import com.ecommerce.ecommerceservice.user.domain.model.User;

import java.util.Optional;

public interface UserRepository {

    User register(User user);

}
