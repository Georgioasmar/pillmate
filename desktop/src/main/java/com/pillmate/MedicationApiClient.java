package com.pillmate;

import com.pillmate.Medication;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.*;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class MedicationApiClient {
    private static final String BASE = "http://localhost:8081/api/medications";
    private final HttpClient http = HttpClient.newHttpClient();
    private final ObjectMapper json = new ObjectMapper();

    /** Load all meds from the server */
    public CompletableFuture<List<Medication>> fetchAll() {
        HttpRequest req = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(BASE))
                .build();

        return http.sendAsync(req, HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::body)
                .thenApply(body -> {
                    try {
                        return json.readValue(body, new TypeReference<List<Medication>>() {});
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                });
    }

    /** Add a new med */
    public CompletableFuture<Medication> create(Medication m) {
        try {
            String payload = json.writeValueAsString(m);
            HttpRequest req = HttpRequest.newBuilder()
                    .POST(HttpRequest.BodyPublishers.ofString(payload))
                    .header("Content-Type","application/json")
                    .uri(URI.create(BASE))
                    .build();

            return http.sendAsync(req, HttpResponse.BodyHandlers.ofString())
                    .thenApply(HttpResponse::body)
                    .thenApply(body -> {
                        try {
                            return json.readValue(body, Medication.class);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    });
        } catch (Exception e) {
            CompletableFuture<Medication> err = new CompletableFuture<>();
            err.completeExceptionally(e);
            return err;
        }
    }

    /** Update existing */
    public CompletableFuture<Void> update(Medication m) {
        try {
            String payload = json.writeValueAsString(m);
            HttpRequest req = HttpRequest.newBuilder()
                    .PUT(HttpRequest.BodyPublishers.ofString(payload))
                    .header("Content-Type","application/json")
                    .uri(URI.create(BASE + "/" + m.getId()))
                    .build();

            return http.sendAsync(req, HttpResponse.BodyHandlers.discarding())
                    .thenApply(r -> null);
        } catch (Exception e) {
            CompletableFuture<Void> err = new CompletableFuture<>();
            err.completeExceptionally(e);
            return err;
        }
    }

    /** Delete by id */
    public CompletableFuture<Void> delete(Long id) {
        HttpRequest req = HttpRequest.newBuilder()
                .DELETE()
                .uri(URI.create(BASE + "/" + id))
                .build();

        return http.sendAsync(req, HttpResponse.BodyHandlers.discarding())
                .thenApply(r -> null);
    }
}
