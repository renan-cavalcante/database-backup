package com.renan_cavalcante.database_backup.service.backup.provider;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class BackupProviderFactory {

    private final Map<String, BackupProvider> providers;

    public BackupProviderFactory(List<BackupProvider> list) {
        this.providers = list.stream()
                .collect(Collectors.toMap(BackupProvider::getTipo, p -> p));
    }

    public BackupProvider get(String tipo) {
        BackupProvider p = providers.get(tipo);
        if (p == null) throw new RuntimeException("Tipo de backup não suportado: " + tipo);
        return p;
    }
}


