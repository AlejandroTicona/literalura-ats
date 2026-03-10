package com.literalura.literalura;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.springframework.stereotype.Component;

@Component
public class ApiClient {

  private static final String URL_BASE = "https://gutendex.com/books/?search=";

  public String getBookData(String bookName) {
    URI uri = URI.create(URL_BASE + bookName.replace(" ", "%20"));
    HttpClient client = HttpClient.newHttpClient();

    HttpRequest request = HttpRequest.newBuilder()
        .uri(uri)
        .GET()
        .build();

    try {
      HttpResponse<String> response =
          client.send(request, HttpResponse.BodyHandlers.ofString());

      return response.body();
    } catch (Exception e) {
      throw new RuntimeException("Error consuming API");
    }
  }
}