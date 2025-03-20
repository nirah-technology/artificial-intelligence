package io.nirahtech.fragments.artificialintelligence.expertsystem.visualizer.mermaid;

public class Condition {
    String fact;
    String value;
    String operator;
    String question;

    public Condition(String fact, String value, String operator, String question) {
        this.fact = fact;
        this.value = value;
        this.operator = operator;
        this.question = question;
    }

    @Override
    public String toString() {
        return "Condition [fact=" + fact + ", value=" + value + ", operator=" + operator + ", question=" + question
                + "]";
    }
    
}
