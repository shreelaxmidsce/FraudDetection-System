import java.util.ArrayList;
import java.util.List;


public class MainApp{
    public static void main(String[] args){
        Order order =new Order(101,75000,"Bglr",5);

        List<FraudRule> rules =new ArrayList<>();
        rules.add(new HighValueOrderRule());
        rules.add(new MultipleOrdersRule());

        FraudChecker checker =new FraudChecker(rules);
        checker.checkOrder(order);
    }
}