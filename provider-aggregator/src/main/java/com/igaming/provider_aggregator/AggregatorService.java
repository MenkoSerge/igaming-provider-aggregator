package com.igaming.provider_aggregator;

import org.springframework.stereotype.Service;

@Service
public class AggregatorService {

    private final ProviderRouter providerRouter;
    private final RequestLogRepository logRepository;

    public AggregatorService(ProviderRouter providerRouter,
                             RequestLogRepository logRepository) {
        this.providerRouter = providerRouter;
        this.logRepository = logRepository;
    }

    public String getLaunchUrl(String providerName,
                               String gameId,
                               String userId,
                               String token) {

        RequestLogEntity log = new RequestLogEntity(
                providerName, "LAUNCH", userId, null, null, "SUCCESS"
        );

        try {
            GameProvider provider = providerRouter.getProvider(providerName);

            String url = provider.getLaunchUrl(gameId, userId, token);

            logRepository.save(log);

            return url;

        } catch (Exception e) {
            log.setErrorMessage(e.getMessage());
            logRepository.save(log);
            throw e;
        }
    }

    // Списать ставку
    public long debit(String providerName,
                      String userId,
                      String txId,
                      long amount) {

        RequestLogEntity log = new RequestLogEntity(
                providerName, "DEBIT", userId, txId, amount, "SUCCESS"
        );

        try {
            GameProvider provider = providerRouter.getProvider(providerName);
            long newBalance = provider.debit(userId, txId, amount);

            log.setResultBalance(newBalance);
            logRepository.save(log);

            return newBalance;

        } catch (Exception e) {
            log.setErrorMessage(e.getMessage());
            logRepository.save(log);
            throw e;
        }
    }

    public long credit(String providerName,
                       String userId,
                       String txId,
                       long amount) {

        RequestLogEntity log = new RequestLogEntity(
                providerName, "CREDIT", userId, txId, amount, "SUCCESS"
        );

        try {
            GameProvider provider = providerRouter.getProvider(providerName);
            long newBalance = provider.credit(userId, txId, amount);

            log.setResultBalance(newBalance);
            logRepository.save(log);

            return newBalance;

        } catch (Exception e) {
            log.setErrorMessage(e.getMessage());
            logRepository.save(log);
            throw e;
        }
    }

    public java.util.List<RequestLogEntity> getLogsByProvider(String providerName) {
        return logRepository.findByProviderName(providerName);
    }

    public java.util.List<RequestLogEntity> getLogsByUser(String userId) {
        return logRepository.findByUserId(userId);
    }
}