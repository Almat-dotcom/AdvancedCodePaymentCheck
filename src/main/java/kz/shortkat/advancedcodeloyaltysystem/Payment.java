package kz.shortkat.advancedcodeloyaltysystem;

import java.math.BigDecimal;
import java.time.Instant;

public class Payment {
    private BigDecimal amount;
    private OperationType operationType;
    private Instant timestamp;

    public Payment(BigDecimal amount, OperationType operationType, Instant timestamp) {
        this.amount = amount;
        this.operationType = operationType;
        this.timestamp = timestamp;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public OperationType getOperationType() {
        return operationType;
    }

    public void setOperationType(OperationType operationType) {
        this.operationType = operationType;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }
}
