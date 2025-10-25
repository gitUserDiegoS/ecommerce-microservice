package com.ecommerce.ecommerceservice.user.infraestructure.adapter.mysqldb;

import com.ecommerce.ecommerceservice.user.domain.model.User;
import com.ecommerce.ecommerceservice.user.domain.model.gateway.UserRepository;
import com.ecommerce.ecommerceservice.user.infraestructure.adapter.mysqldb.entity.UserEntity;
import com.ecommerce.ecommerceservice.user.infraestructure.adapter.mysqldb.mapper.UserMapper;
import com.ecommerce.ecommerceservice.user.infraestructure.adapter.mysqldb.repository.UserRepositoryJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepository {

    private final UserRepositoryJpa jpaRepository;

    @Override
    public User register(User user) {
        UserEntity entity = UserMapper.toEntity(user);

        UserEntity saved = jpaRepository.save(entity);

        return UserMapper.toDomain(saved);
    }
}
