import java.util.List;


public class FraudChecker {
    private List<FraudRule> rules;

    public FraudChecker(List<FraudRule> rules ){
        this.rules=rules;

    }
    public void checkOrder(Order order)
    {
        for(FraudRule rule :rules ){
            if(rule.isFraud(order)){
                System.out.println(" Farud Deteacted "+rule.getRuleName());

            }
        }
        System.out.println(" order is safe");
    }
}
