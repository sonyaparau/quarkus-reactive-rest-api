package org.quarkus.reactive.repository;

import io.quarkus.hibernate.reactive.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.quarkus.reactive.entity.User;

/**
 * Repository for managing {@link User} entities using reactive Panache.
 * <p>
 * This repository extends {@link PanacheRepository} which provides common
 * reactive database operations.
 *
 * @see PanacheRepository
 * @see User
 */
@ApplicationScoped
public class UserRepository implements PanacheRepository<User> {
}
