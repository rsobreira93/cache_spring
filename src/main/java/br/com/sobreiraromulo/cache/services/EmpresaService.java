package br.com.sobreiraromulo.cache.services;

import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import br.com.sobreiraromulo.cache.entities.Empresa;
import br.com.sobreiraromulo.cache.repositories.EmpresaRepository;

@Service
public class EmpresaService {

  private final EmpresaRepository empresaRepository;

  public EmpresaService(EmpresaRepository empresaRepository) {
    this.empresaRepository = empresaRepository;
  }

  @Cacheable("empresas")
  public List<Empresa> findAllWithCache() {
    return findAll();
  }

  public List<Empresa> findAll() {
    return empresaRepository.findAll();
  }

}
