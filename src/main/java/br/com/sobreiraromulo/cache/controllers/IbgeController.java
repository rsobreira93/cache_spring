package br.com.sobreiraromulo.cache.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.sobreiraromulo.cache.cloud.IbgeResponse;
import br.com.sobreiraromulo.cache.services.IbgeService;

@RestController
@RequestMapping("/ibge")
public class IbgeController {

    private final IbgeService ibgeService;

    public IbgeController(IbgeService ibgeService) {
        this.ibgeService = ibgeService;
    }

    @GetMapping
    public ResponseEntity<List<IbgeResponse>> findAllCities(@RequestParam String state) {
        return ResponseEntity.ok(ibgeService.findAllCities(state));
    }
  
}
