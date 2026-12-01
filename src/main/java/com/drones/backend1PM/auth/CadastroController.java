package com.drones.backend1PM.auth;

import com.drones.backend1PM.dto.CadastroRequest;
import com.drones.backend1PM.dto.ContaResponse;
import com.drones.backend1PM.service.ContaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/register")
@CrossOrigin("*")
@RequiredArgsConstructor
public class CadastroController {

    private final ContaService contaService;

    @PostMapping
    public ResponseEntity<ContaResponse> cadastrar(@Valid @RequestBody CadastroRequest request) {
        ContaResponse response = ContaResponse.de(contaService.registrar(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
