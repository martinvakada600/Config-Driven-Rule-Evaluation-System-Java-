package rule;

import enums.*;
import java.util.ArrayList;
import java.util.List;
import model.VisaDecision;

public class VisaRuleStore {

    private final RuleRepository repository;

    public VisaRuleStore(RuleRepository repository) {
        this.repository = repository;
    }

    public VisaDecision evaluate(
            Country destination,
            Country passport,
            TravelPurpose purpose,
            int stayDays) {

        List<String> warnings = new ArrayList<>();

        if (stayDays <= 0) {
            warnings.add("Invalid stay duration");
        }

        List<VisaRule> matches =
                repository.findMatchingRules(destination, passport, purpose, stayDays);
   // No match found ----------------------
        if (matches.isEmpty()) {
            warnings.add("No matching visa rule found");
            return new VisaDecision(
                    true,
                    VisaType.NONE,
                    List.of(),
                    0,
                    warnings
            );
        }

// Multiple matches found  -------------------
        if (matches.size() > 1) {
            warnings.add("Multiple matching rules found, using first");
        }

        VisaRule rule = matches.get(0);
        
// only one match found
        return new VisaDecision(
                rule.isVisaRequired(),
                rule.getVisaType(),
                rule.getRequiredDocuments(),
                rule.getProcessingDays(),
                warnings
        );
    }
}
