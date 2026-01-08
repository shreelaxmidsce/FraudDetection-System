public class MultipleOrdersRule implements FraudRule{

    @Override
    public boolean isFraud(Order order)
    {
       return order.getTimeGap() < 10;

    }

    @Override
    public String getRuleName()
    {
        return "Multiple order in short Time Rule";
        
    }
    
}
