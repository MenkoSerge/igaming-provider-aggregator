package com.igaming.provider_aggregator;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "request_logs")
public class RequestLogEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String providerName;

    private String operationType;

    private String userId;

    private String txId;

    private Long amount;

    private Long resultBalance;

    private String status;

    private String errorMessage;

    private LocalDateTime createdAt;

    public RequestLogEntity() {}

    public RequestLogEntity(String providerName,
                            String operationType,
                            String userId,
                            String txId,
                            Long amount,
                            String status) {
        this.providerName = providerName;
        this.operationType = operationType;
        this.userId = userId;
        this.txId = txId;
        this.amount = amount;
        this.status = status;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId()
    { return id; }

    public String getProviderName()
    { return providerName; }

    public String getOperationType()
    { return operationType; }

    public String getUserId()
    { return userId; }

    public String getTxId()
    { return txId; }

    public Long getAmount()
    { return amount; }

    public Long getResultBalance()
    { return resultBalance; }

    public String getStatus()
    { return status; }

    public String getErrorMessage()
    { return errorMessage; }

    public LocalDateTime getCreatedAt()
    { return createdAt; }

    public void setResultBalance(Long resultBalance) {
        this.resultBalance = resultBalance;
    }
    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}
