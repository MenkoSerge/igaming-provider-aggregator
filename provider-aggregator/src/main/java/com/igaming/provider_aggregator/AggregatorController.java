package com.igaming.provider_aggregator;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/aggregator")
public class AggregatorController {

    private final AggregatorService aggregatorService;

    public AggregatorController(AggregatorService aggregatorService) {
        this.aggregatorService = aggregatorService;
    }

    @GetMapping("/providers")
    public List<String> getProviders() {
        return aggregatorService.getLogsByProvider("pragmatic")
                .stream()
                .map(RequestLogEntity::getProviderName)
                .distinct()
                .toList();
    }

    @GetMapping("/launch")

    public String getLaunchUrl(
            @RequestParam String provider,
            @RequestParam String gameId,
            @RequestParam String userId,
            @RequestParam String token) {
        return aggregatorService.getLaunchUrl(provider, gameId, userId, token);
    }

    @PostMapping("/debit")

    public long debit(
            @RequestParam String provider,
            @RequestParam String userId,
            @RequestParam String txId,
            @RequestParam long amount) {
        return aggregatorService.debit(provider, userId, txId, amount);
    }

    @PostMapping("/credit")
    public long credit(
            @RequestParam String provider,
            @RequestParam String userId,
            @RequestParam String txId,
            @RequestParam long amount) {
        return aggregatorService.credit(provider, userId, txId, amount);
    }

    @GetMapping("/logs/provider/{providerName}")
    public List<RequestLogEntity> getLogsByProvider(
            @PathVariable String providerName) {
        return aggregatorService.getLogsByProvider(providerName);
    }

    @GetMapping("/logs/user/{userId}")
    public List<RequestLogEntity> getLogsByUser(
            @PathVariable String userId) {
        return aggregatorService.getLogsByUser(userId);
    }
}
