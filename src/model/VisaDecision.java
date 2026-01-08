package model;

import enums.*;
import java.util.List;

public final class VisaDecision {

    private final boolean visaRequired;
    private final VisaType visaType;
    private final List<DocumentType> documents;
    private final int processingDays;
    private final List<String> warnings;

    public VisaDecision(
            boolean visaRequired,
            VisaType visaType,
            List<DocumentType> documents,
            int processingDays,
            List<String> warnings) {

        this.visaRequired = visaRequired;
        this.visaType = visaType;
        this.documents = documents;
        this.processingDays = processingDays;
        this.warnings = warnings;
    }

    @Override
    public String toString() {
        return "VisaDecision{" +
                "visaRequired=" + visaRequired +
                ", visaType=" + visaType +
                ", documents=" + documents +
                ", processingDays=" + processingDays +
                ", warnings=" + warnings +
                '}';
    }
}
