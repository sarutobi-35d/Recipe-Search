package com.fadil.recipes.exception;

import com.fadil.recipes.dto.ErrorResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.time.Instant;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RecipeNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleNotFound(
            RecipeNotFoundException ex, HttpServletRequest request) {

        log.warn("Recette introuvable : {}", ex.getMessage());
        return buildResponse(HttpStatus.NOT_FOUND, "Recette introuvable.", request);
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<ErrorResponseDTO> handleValidation(
            HandlerMethodValidationException ex, HttpServletRequest request) {

        log.warn("Requête invalide : {}", ex.getMessage());
        return buildResponse(HttpStatus.BAD_REQUEST,
                "Le terme de recherche ne doit pas être vide et l'identifiant doit être numérique.",
                request);
    }

    @ExceptionHandler(ResourceAccessException.class)
    public ResponseEntity<ErrorResponseDTO> handleProviderUnavailable(
            ResourceAccessException ex, HttpServletRequest request) {

        log.error("Fournisseur injoignable ou trop lent", ex);
        return buildResponse(HttpStatus.SERVICE_UNAVAILABLE,
                "Le service de recettes est momentanément indisponible. Veuillez réessayer plus tard.",
                request);
    }

    @ExceptionHandler(RestClientException.class)
    public ResponseEntity<ErrorResponseDTO> handleProviderError(
            RestClientException ex, HttpServletRequest request) {

        log.error("Réponse inattendue du fournisseur", ex);
        return buildResponse(HttpStatus.BAD_GATEWAY,
                "Le service de recettes a renvoyé une réponse inattendue.",
                request);
    }

    private ResponseEntity<ErrorResponseDTO> buildResponse(
            HttpStatus status, String message, HttpServletRequest request) {

        ErrorResponseDTO body = new ErrorResponseDTO();
        body.setTimestamp(Instant.now());
        body.setStatus(status.value());
        body.setError(status.getReasonPhrase());
        body.setMessage(message);
        body.setPath(request.getRequestURI());

        return ResponseEntity.status(status).body(body);
    }

}
