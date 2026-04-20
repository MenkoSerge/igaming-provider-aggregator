package com.igaming.provider_aggregator;

import org.springframework.stereotype.Component;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

@Component
public class PragmaticProvider implements GameProvider{


    private  Map<String, Long> balances = new HashMap<>();

    public PragmaticProvider(){
        balances.put("user-1", 10000L);
        balances.put("user-2", 5000L);
    }


    @Override
    public String getLaunchUrl(String gameId, String userId, String token) {
        return "https://mock.pragmatic.com/launch" +
                "?gameId=" + gameId +
                "&userId=" + userId +
                "&token=" + token +
                "&provider=pragmatic";
    }

    @Override
    public long debit(String userId, String txId, long amount) {
        long balance = balances.getOrDefault(userId,0L);

        if (balance < amount) {
            throw new IllegalArgumentException(
                    "Pragmatic: insufficient funds for user " + userId
            );
        }
        long newBalance = balance - amount;
        balances.put(userId, newBalance);

        System.out.println("Pragmatic debit: user=" + userId +
                " txId=" + txId +
                " amount=" + amount +
                " newBalance=" + newBalance);


        return newBalance;
    }

    @Override
    public long credit(String userId, String txId, long amount) {
        long balance = balances.getOrDefault(userId, 0L);

        long newBalance = balance + amount;
        balances.put(userId, newBalance);

        System.out.println("Pragmatic credit: user=" + userId +
                " txId=" + txId +
                " amount=" + amount +
                " newBalance=" + newBalance);

        return newBalance;
    }

    @Override
    public String getName() {
        return "pragmatic";
    }
}