package com.example.API_Gateway.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/fallback")
public class FallbackController {
    
    @GetMapping("/pedidos")
    public ResponseEntity<Map<String, String>> pedidosFallback() {
        Map<String, String> response = new HashMap<>();
        response.put("error", "Servicio de Pedidos no disponible temporalmente");
        response.put("message", "Por favor, intente nuevamente más tarde");
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response);
    }
    
    @GetMapping("/productos")
    public ResponseEntity<Map<String, String>> productosFallback() {
        Map<String, String> response = new HashMap<>();
        response.put("error", "Servicio de Productos no disponible temporalmente");
        response.put("message", "Por favor, intente nuevamente más tarde");
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response);
    }
    
    @GetMapping("/categorias")
    public ResponseEntity<Map<String, String>> categoriasFallback() {
        Map<String, String> response = new HashMap<>();
        response.put("error", "Servicio de Categorías no disponible temporalmente");
        response.put("message", "Por favor, intente nuevamente más tarde");
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response);
    }
    
    @GetMapping("/usuarios")
    public ResponseEntity<Map<String, String>> usuariosFallback() {
        Map<String, String> response = new HashMap<>();
        response.put("error", "Servicio de Usuarios no disponible temporalmente");
        response.put("message", "Por favor, intente nuevamente más tarde");
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response);
    }
    
    @GetMapping("/auth")
    public ResponseEntity<Map<String, String>> authFallback() {
        Map<String, String> response = new HashMap<>();
        response.put("error", "Servicio de Autenticación no disponible temporalmente");
        response.put("message", "Por favor, intente nuevamente más tarde");
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response);
    }
}