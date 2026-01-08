package rule;

import enums.*;

import java.util.List;

public class VisaRule {

    private Country destinationCountry;
    private Country passportCountry;
    private TravelPurpose purpose;
    private int maxStayDays;
    private boolean visaRequired;
    private VisaType visaType;
    private List<DocumentType> requiredDocuments;
    private int processingDays;

    public Country getDestinationCountry() {
        return destinationCountry;
    }

    public Country getPassportCountry() {
        return passportCountry;
    }

    public TravelPurpose getPurpose() {
        return purpose;
    }

    public int getMaxStayDays() {
        return maxStayDays;
    }

    public boolean isVisaRequired() {
        return visaRequired;
    }

    public VisaType getVisaType() {
        return visaType;
    }

    public List<DocumentType> getRequiredDocuments() {
        return requiredDocuments;
    }

    public int getProcessingDays() {
        return processingDays;
    }
}
