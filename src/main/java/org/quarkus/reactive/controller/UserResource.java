package org.quarkus.reactive.controller;

import io.quarkus.hibernate.reactive.panache.common.WithSession;
import io.smallrye.common.annotation.NonBlocking;
import io.smallrye.mutiny.Multi;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.quarkus.reactive.dto.UserDTO;
import org.quarkus.reactive.service.UserService;

import java.util.List;

/**
 * REST resource for managing user-related operations.
 * This resource demonstrates the reactive programming capabilities of Quarkus.
 */
@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserResource {

    @Inject
    UserService userService;

    /**
     * GET /users - Retrieves all users from the database
     * Returns a Uni containing a list of all users
     */
    @WithSession
    @GET
    // @Blocking -> explain also with this annotation; Needed only if calling blocking code inside a reactive method - not here
    // @NonBlocking NOT needed - Quarkus auto-detects from return type
    public Uni<List<UserDTO>> getAllUsers() {
        final Thread thread = Thread.currentThread();
        System.out.println("Thread in the resource: " + thread.getName()
                + " | ID: " + thread.getId()
                + " | State: " + thread.getState());

        return userService.getAllUsers();
    }

    /**
     * GET /users/stream - Retrieves all users as a reactive stream (one by one).
     */
    @GET
    @Path("/stream")
    @Produces(MediaType.SERVER_SENT_EVENTS)
    public Multi<UserDTO> getAllUsersAsStream() {
        final Thread thread = Thread.currentThread();
        System.out.println("Thread in the resource (stream): " + thread.getName()
                + " | ID: " + thread.getId()
                + " | State: " + thread.getState());

        return userService.getAllUsersAsStream();
    }

}
