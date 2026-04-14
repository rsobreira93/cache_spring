package br.com.sobreiraromulo.cache.services;

import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import br.com.sobreiraromulo.cache.cloud.Ibge;
import br.com.sobreiraromulo.cache.cloud.IbgeResponse;

@Service
public class IbgeService {

    private final Ibge ibge;

    public IbgeService(Ibge ibge) {
        this.ibge = ibge;
    }

    @Cacheable(value = "state", condition = "#state.equalsIgnoreCase('RN')")  
    public List<IbgeResponse> findAllCities(String state) {
        System.out.println("vai buscar no IBGE");
        return ibge.findAllCidades(state);
    }

}
