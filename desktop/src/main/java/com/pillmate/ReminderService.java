package com.pillmate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import javafx.application.Platform;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ReminderService {
    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper()
            .registerModule(new JavaTimeModule());

    /** Fetch all reminders from your Spring Boot backend */
    public CompletableFuture<List<Reminder>> getAll() {
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8081/api/reminders"))
                .GET()
                .build();

        return client.sendAsync(req, HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::body)
                .thenApply(json -> {
                    try {
                        return mapper.readValue(
                                json,
                                new TypeReference<List<Reminder>>() {}
                        );
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                });
    }

    /** Tell the backend this reminder was taken */
    public CompletableFuture<Void> markAsTaken(long id) {
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8081/api/reminders/" + id + "/taken"))
                .PUT(HttpRequest.BodyPublishers.noBody())
                .build();

        return client.sendAsync(req, HttpResponse.BodyHandlers.discarding())
                .thenApply(r -> null);
    }

    /** Delete a reminder on the server */
    public CompletableFuture<Void> deleteReminder(long id) {
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8081/api/reminders/" + id))
                .DELETE()
                .build();
        return client.sendAsync(req, HttpResponse.BodyHandlers.discarding())
                .thenApply(r -> null);
    }

}
