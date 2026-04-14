package br.com.sobreiraromulo.cache.services;

import java.util.List;
import java.util.Objects;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CachePut;
import org.springframework.stereotype.Service;

import br.com.sobreiraromulo.cache.entities.Empresa;

@Service
public class CacheService {
  
    private final CacheManager cacheManager;
    private final EmpresaService empresaService;

    public CacheService(CacheManager cacheManager, EmpresaService empresaService) {
        this.cacheManager = cacheManager;
        this.empresaService = empresaService;
    }

    public void evictAllCacheValues(String cacheName) {
        Objects.requireNonNull(cacheManager.getCache(cacheName)).clear();
    }

    @CachePut("empresas")
    public List<Empresa> atualizarCacheEmpresas() {
       return empresaService.findAll();
    }
}
