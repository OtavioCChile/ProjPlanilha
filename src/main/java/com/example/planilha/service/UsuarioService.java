package com.example.planilha.service;


import com.example.planilha.model.Usuario;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class UsuarioService {

    private final String URL = "http://localhost:8081/usuario";

    private RestTemplate restTemplate = new RestTemplate();

    public List<Usuario> findAll() {
        ResponseEntity<Usuario[]> response =
                restTemplate.getForEntity(URL, Usuario[].class);
        return Arrays.asList(response.getBody());
    }

    public Usuario save(@RequestBody Usuario usuario) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Usuario> request = new HttpEntity<>(usuario, headers);

        ResponseEntity<Usuario> response =
                restTemplate.postForEntity(URL, request, Usuario.class);

        return response.getBody();
    }

}
