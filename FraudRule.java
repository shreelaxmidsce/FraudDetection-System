public interface FraudRule {
    boolean isFraud(Order order);
    String getRuleName();
    
}
