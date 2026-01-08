import enums.*;
import java.util.List;
import java.util.Scanner;
import model.VisaDecision;
import rule.*;

public class Main {

    public static void main(String[] args) {

        RuleLoader loader = new RuleLoader();
        List<VisaRule> rules = loader.loadRules("config/visa-rules.json");

        RuleRepository repository = new RuleRepository(rules);
        VisaRuleStore evaluator = new VisaRuleStore(repository);

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter destination country (INDIA, USA, UK, UAE): ");
        Country destination = Country.valueOf(sc.nextLine().toUpperCase());

        System.out.println("Enter passport country (INDIA, USA, UK, UAE): ");
        Country passport = Country.valueOf(sc.nextLine().toUpperCase());

        System.out.println("Enter travel purpose (TOURISM, BUSINESS, STUDY): ");
        TravelPurpose purpose = TravelPurpose.valueOf(sc.nextLine().toUpperCase());

        System.out.println("Enter stay duration (in days): ");
        int stayDays = sc.nextInt();

        VisaDecision decision = evaluator.evaluate(
                destination,
                passport,
                purpose,
                stayDays
        );

        System.out.println("\nVisa Decision:");
        System.out.println(decision);

        sc.close();
    }
}
