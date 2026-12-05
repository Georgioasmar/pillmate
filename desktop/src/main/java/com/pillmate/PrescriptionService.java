package com.pillmate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.net.URI;
import java.net.http.*;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class PrescriptionService {
    private static final String BASE = "http://localhost:8081/api/prescriptions";
    private final HttpClient client;
    private final ObjectMapper mapper;

    public PrescriptionService() {
        this.client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(5))
                .build();

        // Build an ObjectMapper that:
        //  1) Registers JavaTime for LocalDate
        //  2) Ignores unknown props (like id)
        //  3) Disables *all* field/creator/is-getter detection
        //  4) Enables only actual public getters & setters
        this.mapper = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
                .configure(MapperFeature.AUTO_DETECT_FIELDS, false)
                .configure(MapperFeature.AUTO_DETECT_CREATORS, false)
                .configure(MapperFeature.AUTO_DETECT_IS_GETTERS, false)
                .configure(MapperFeature.AUTO_DETECT_GETTERS, true)
                .configure(MapperFeature.AUTO_DETECT_SETTERS, true);
    }

    public CompletableFuture<List<Prescription>> getAll() {
        HttpRequest req = HttpRequest.newBuilder(URI.create(BASE))
                .GET()
                .build();
        return client.sendAsync(req, HttpResponse.BodyHandlers.ofString())
                // Log the raw JSON response
                .thenApply(resp -> {
                    String json = resp.body();
                    System.out.println("📥 GET /api/prescriptions response = " + json);
                    return json;
                })
                .thenApply(json -> {
                    try {
                        return mapper.readValue(json,
                                new TypeReference<List<Prescription>>() {});
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                });

    }

    public CompletableFuture<Prescription> add(Prescription p) {
        try {
            String payload = mapper.writeValueAsString(p);
            System.out.println("📤 POST /api/prescriptions  payload = " + payload);
            HttpRequest req = HttpRequest.newBuilder(URI.create(BASE))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(payload))
                    .build();
            return client.sendAsync(req, HttpResponse.BodyHandlers.ofString())
                    .thenApply(HttpResponse::body)
                    .thenApply(json -> {
                        try {
                            return mapper.readValue(json, Prescription.class);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    });
        } catch (Exception ex) {
            CompletableFuture<Prescription> failed = new CompletableFuture<>();
            failed.completeExceptionally(ex);
            return failed;
        }
    }

    public CompletableFuture<Prescription> update(Prescription p) {
        try {
            // Log the JSON you’re PUT-ting when editing:
            String payload = mapper.writeValueAsString(p);
            System.out.println("📤 PUT /api/prescriptions/" + p.getId()
                    + "  payload = " + payload);

            HttpRequest req = HttpRequest.newBuilder(URI.create(BASE + "/" + p.getId()))
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(payload))
                    .build();

            return client.sendAsync(req, HttpResponse.BodyHandlers.ofString())
                    .thenApply(HttpResponse::body)
                    .thenApply(json -> {
                        try {
                            return mapper.readValue(json, Prescription.class);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    });
        } catch (Exception ex) {
            CompletableFuture<Prescription> failed = new CompletableFuture<>();
            failed.completeExceptionally(ex);
            return failed;
        }
    }



    // at the bottom of PrescriptionService.java
    public CompletableFuture<Void> delete(long id) {
        HttpRequest req = HttpRequest.newBuilder(URI.create(BASE + "/" + id))
                .DELETE()
                .build();
        return client.sendAsync(req, HttpResponse.BodyHandlers.discarding())
                .thenAccept(resp -> {
                    if (resp.statusCode() >= 400) {
                        throw new RuntimeException("Delete failed: " + resp.statusCode());
                    }
                });
    }

}
