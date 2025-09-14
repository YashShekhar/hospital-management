package dev.yashshekhar.hospitalmanagement.repository;

import dev.yashshekhar.hospitalmanagement.entity.User;
import dev.yashshekhar.hospitalmanagement.entity.type.AuthProviderType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);

    Optional<User> findByProviderIdAndProviderType(String providerId, AuthProviderType providerType);
}
