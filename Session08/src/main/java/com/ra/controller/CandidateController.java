package com.ra.controller;

import com.ra.model.dto.CandidateDTO;
import com.ra.service.CandidateService;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Valid;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api/v1/candidates")
public class CandidateController {
    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @PostMapping(value = "/apply", consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> apply(@RequestPart("candidate") String candidateJson, @RequestPart("cv") MultipartFile cv) {
        ObjectMapper mapper = new ObjectMapper();
        CandidateDTO candidate = mapper.readValue(candidateJson, CandidateDTO.class);
        Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

        Set<ConstraintViolation<CandidateDTO>> violations = validator.validate(candidate);

        if (!violations.isEmpty()) {
            Map<String, String> errors = new HashMap<>();
            for (ConstraintViolation<CandidateDTO> v : violations) {
                errors.put(v.getPropertyPath().toString(), v.getMessage());
            }

            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "errors", errors
            ));
        }
        return ResponseEntity.ok(candidateService.apply(candidate, cv));
    }
}