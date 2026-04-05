package kz.shortkat.advancedcodeloyaltysystem;

public class LimitCheckResult {
    private boolean allowed;
    private LimitExceededReason reason;
    private String message;

    public LimitCheckResult(boolean allowed, LimitExceededReason reason, String message) {
        this.allowed = allowed;
        this.reason = reason;
        this.message = message;
    }

    public static LimitCheckResult allowed() {
        return new LimitCheckResult(true, null, "Payment is allowed");
    }

    public static LimitCheckResult rejected(LimitExceededReason reason, String message) {
        return new LimitCheckResult(false, reason, message);
    }

    public boolean isAllowed() {
        return allowed;
    }

    public void setAllowed(boolean allowed) {
        this.allowed = allowed;
    }

    public LimitExceededReason getReason() {
        return reason;
    }

    public void setReason(LimitExceededReason reason) {
        this.reason = reason;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
