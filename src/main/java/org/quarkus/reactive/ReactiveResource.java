package org.quarkus.reactive;

import io.smallrye.mutiny.Multi;
import io.smallrye.mutiny.Uni;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/reactive")
public class ReactiveResource {

    /**
     * REACTIVE TYPE (Uni) - Automatic Event Loop
     * When you return Uni/Multi, Quarkus automatically runs on EVENT LOOP!
     * No @NonBlocking annotation needed.
     */
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public Uni<String> reactiveEndpoint() {
        final String threadName = Thread.currentThread().getName();
        System.out.println("Reactive (Uni) endpoint - Thread: " + threadName);

        // This automatically runs on the event loop
        return Uni.createFrom().item(() -> {

            String uniThreadName = Thread.currentThread().getName();
            System.out.println("  Inside Uni - Thread: " + uniThreadName);
            return "Reactive (Uni) - Thread: " + uniThreadName;
        });
    }

    @GET
    @Path("/multi")
    @Produces(MediaType.TEXT_PLAIN)
    public Multi<String> reactiveEndpointWithMulti() {
        final String threadName = Thread.currentThread().getName();
        System.out.println("Reactive (Uni) endpoint - Thread: " + threadName);

        // This automatically runs on the event loop
        return Multi.createFrom().items("Item 1", "Item 2", "Item 3");
    }

}
