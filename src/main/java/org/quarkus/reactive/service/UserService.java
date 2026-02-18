package org.quarkus.reactive.service;

import io.quarkus.hibernate.reactive.panache.Panache;
import io.smallrye.mutiny.Multi;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.quarkus.reactive.dto.UserDTO;
import org.quarkus.reactive.entity.User;
import org.quarkus.reactive.repository.UserRepository;

import java.util.List;

/**
 * Service class for user-related business logic.
 * This service acts as an intermediary layer between the REST controller and the data access layer. It provides methods
 * for retrieving and manipulating user data in a reactive manner.
 *
 * @see UserRepository
 * @see User
 * @see UserDTO
 */
@ApplicationScoped
public class UserService {

    @Inject
    UserRepository userRepository;

    /**
     * Retrieves all users from the database and maps them to DTOs
     *
     * @return Uni containing a list of UserDTOs
     */
    public Uni<List<UserDTO>> getAllUsers() {
        final Thread thread = Thread.currentThread();
        System.out.println("Thread in the service: " + thread.getName()
                + " | ID: " + thread.getId()
                + " | State: " + thread.getState());

        return userRepository.listAll()
                .onItem().transform(users -> users.stream()
                        .map(this::mapToDTO)
                        .toList());
    }

    /**
     * Retrieves all users as a reactive stream (Multi).
     * <p>
     * Unlike {@link #getAllUsers()} which returns all users at once in a Uni,
     * this method streams users one by one as they are retrieved from the database.
     * This is more memory-efficient for large datasets.
     *
     * @return Multi-emitting UserDTO items one by one
     */
    public Multi<UserDTO> getAllUsersAsStream() {
        final Thread thread = Thread.currentThread();
        System.out.println("Thread in the service (stream): " + thread.getName()
                + " | ID: " + thread.getId()
                + " | State: " + thread.getState());

        return Panache.withSession(() -> userRepository.listAll())
                .onItem().transformToMulti(users -> Multi.createFrom().iterable(users))
                .map(this::mapToDTO);
    }

    /**
     * Maps a User entity to a UserDTO
     */
    private UserDTO mapToDTO(final User user) {
        return new UserDTO(user.id, user.name, user.age);
    }
}
