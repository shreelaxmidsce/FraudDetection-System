public class HighValueOrderRule implements FraudRule {

    @Override 
    public boolean isFraud(Order order)
    {
        return order.getAmount()> 50000;

    }
    @Override
    public String getRuleName()
    {
        return "High Value Order Rule";

    }
}
