package br.com.sobreiraromulo.cache.scheduler;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class CacheScheduler {

    private static final Logger LOG = LoggerFactory.getLogger(CacheScheduler.class);

    @Scheduled(fixedDelay = 30, timeUnit = TimeUnit.SECONDS)
    @CacheEvict("empresas")
    public void clearEmpresasCache() {
        LOG.info("Executando limpeza do cache de empresas agora: " + LocalDateTime.now());
    }
}
