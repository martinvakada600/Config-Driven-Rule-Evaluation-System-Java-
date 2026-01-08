package rule;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.Arrays;
import java.util.List;

public class RuleLoader {

    public List<VisaRule> loadRules(String path) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            VisaRule[] rules = mapper.readValue(
                    new File(path),
                    VisaRule[].class
            );
            return Arrays.asList(rules);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load visa rules", e);
        }
    }
}
