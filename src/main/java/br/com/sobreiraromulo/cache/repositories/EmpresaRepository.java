package br.com.sobreiraromulo.cache.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.sobreiraromulo.cache.entities.Empresa;

public interface EmpresaRepository extends JpaRepository<Empresa, Long>{
  
}
