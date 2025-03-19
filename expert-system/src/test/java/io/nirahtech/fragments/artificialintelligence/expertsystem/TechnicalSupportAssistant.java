package io.nirahtech.fragments.artificialintelligence.expertsystem;

public class TechnicalSupportAssistant {
    private static TechnicalSupportAssistant instance;

    public static TechnicalSupportAssistant getInstance() {
        return instance;
    }

    private final ExpertSystem expertSystem;

    private TechnicalSupportAssistant(final ExpertSystem expertSystem) {
        this.expertSystem = expertSystem;
    }

}