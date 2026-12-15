package com.devsu.hackerearth.backend.account.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

import org.springframework.stereotype.Service;

@Service
public class ClientAsyncService {

private final HttpClient httpClient;

public ClientAsyncService(){
  this.httpClient = HttpClient.newHttpClient();
}

public CompletableFuture<String> getClientById(Long clientId){
  HttpRequest request = HttpRequest.newBuilder().uri(URI.create("http://localhost:8001/api/clients/" +  clientId)).GET().build();

  return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenApply(HttpResponse::body);

}


public CompletableFuture<String> getAllClients(){
  HttpRequest request = HttpRequest.newBuilder().uri(URI.create("http://localhost:8001/api/clients")).GET().build();

  //return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenApply(HttpResponse::body);
    return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenApply(response -> {
      System.out.println("RESPUESTA DEL CLIENTE: " + response.statusCode());
      System.out.println("BODY DEL CLIENTE " + response.body());
      return response.body();
    });
}


public CompletableFuture<String> createClient(String clientJson){
  HttpRequest request = HttpRequest.newBuilder().uri(URI.create("http://localhost:8001/api/clients/")).header("Content-Type", "application/json").POST(HttpRequest.BodyPublishers.ofString(clientJson)).build();

  return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenApply(HttpResponse::body);

}

public CompletableFuture<String> updateClient(Long clientId, String clientJson){
    HttpRequest request = HttpRequest.newBuilder().uri(URI.create("http://localhost:8001/api/clients/" + clientId)).header("Content-Type", "application/json").PUT(HttpRequest.BodyPublishers.ofString(clientJson)).build();

      return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenApply(HttpResponse::body);

}

public CompletableFuture<String> partialUpdateClient(Long clientId, String clientJson){
    HttpRequest request = HttpRequest.newBuilder().uri(URI.create("http://localhost:8001/api/clients/" + clientId)).header("Content-Type", "application/json").method("PATCH", HttpRequest.BodyPublishers.ofString(clientJson)).build();

      return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenApply(HttpResponse::body);
}

public CompletableFuture<String> deleteClient(Long clientId){
    HttpRequest request = HttpRequest.newBuilder().uri(URI.create("http://localhost:8001/api/clients/" + clientId)).DELETE().build();

      return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenApply(HttpResponse::body);

}

}
