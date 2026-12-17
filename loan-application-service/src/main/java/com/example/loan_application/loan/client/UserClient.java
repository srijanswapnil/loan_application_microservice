package com.example.loan_application.loan.client;

import com.example.loan_application.loan.dto.UserResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Component
public class UserClient {

    private final RestClient userRestClient;

    public UserClient(RestClient userRestClient) {
        this.userRestClient = userRestClient;
    }

    public Optional<UserResponseDto> getUserById(Long userId) {
        try {
            UserResponseDto user = userRestClient.get()
                    .uri("/user/{id}", userId)
                    .retrieve()
                    .body(UserResponseDto.class);
            return Optional.ofNullable(user);
        } catch (HttpClientErrorException.NotFound ex) {
            return Optional.empty();
        } catch (RestClientException ex) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Unable to reach user-service",
                    ex
            );
        }
    }
}
