package com.igaming.provider_aggregator;

public interface GameProvider {

    String getLaunchUrl(String gameId, String userId, String token);

    long debit (String userId, String txId,  long amount);

    long credit ( String userId, String txId, long amount);

    String getName();



}
