package io.nirahtech.fragments.artificialintelligence.nlp.pos;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import io.nirahtech.fragments.artificialintelligence.expertsystem.ExpertSystem;

public class Tagger {

    private static Tagger instance = null;

    private static final Map<String, Tags> WORDS_TAGS_CACHE = new HashMap<>();

    static {
        WORDS_TAGS_CACHE.put("le", Tags.DET);
        WORDS_TAGS_CACHE.put("chat", Tags.NOUN);
        WORDS_TAGS_CACHE.put("mange", Tags.VERB);
        WORDS_TAGS_CACHE.put("rapidement", Tags.ADV);
    }
    
    public static Tagger getInstance() {
        if (Objects.isNull(instance)) {
            instance = new Tagger();
        }
        return instance;
    }

    private final ExpertSystem expertSystem;
// 
    private Tagger() {
        this.expertSystem = new ExpertSystem(null);
        this.initializeExpertSystemWithRules();
    }

    private void initializeExpertSystemWithRules() {
        this.expertSystem.addRule(null);
        // this.expertSystem.
        this.expertSystem.resolve();
    }

    public static Tags tagWord(Token[] sentence, int index) {
        
        String word = sentence[index].value();

        // Règle simple : un mot après "mange" est probablement un adverbe
        if (index > 0 && sentence[index - 1].value().equalsIgnoreCase("mange")) {
            return Tags.ADV;
        }
        return WORDS_TAGS_CACHE.getOrDefault(word.toLowerCase(), Tags.UNKN);
    }


    public static void main(String[] args) {
        String sentence = "Le chat mange rapidement.";
        Token[] tokens = Tokenizer.tokenize(sentence);

        for (int i = 0; i < tokens.length; i++) {
            Tags tag = tagWord(tokens, i);
            System.out.println(tokens[i] + " -> " + tag);
        }
    }
}
