package com.igaming.provider_aggregator;

import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class ProviderRouter {

    private final Map<String, GameProvider> providers;

    public ProviderRouter(List<GameProvider> providerList) {
        this.providers = providerList.stream()
                .collect(Collectors.toMap(
                        GameProvider::getName,
                        Function.identity()
                ));
        System.out.println("Загружены провайдеры: " + providers.keySet());

    }

    public GameProvider getProvider(String providerName) {
        GameProvider provider = providers.get(providerName);
        if (provider == null) {
            throw new IllegalArgumentException(
                    "Unknown provider: " + providerName +
                            ". Available: " + providers.keySet()
            );
        }

        return provider;
    }
    public List<String> getAvailableProviders() {
        return List.copyOf(providers.keySet());
    }
}
