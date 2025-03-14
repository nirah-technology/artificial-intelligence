package io.nirahtech.fragments.artificialintelligence.nlp.word2vec;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import io.nirahtech.fragments.artificialintelligence.nlp.pos.Token;

public final class Vocabulary {
    private final Map<Token, Integer> wordToIndex;
    private final Map<Integer, Token> indexToWord;

    public Vocabulary() {
        this.wordToIndex = new HashMap<>();
        this.indexToWord = new HashMap<>();
    }
    
    public void buildVocabulary(final List<Token> tokens) {
        Set<Token> uniqueWords = new HashSet<>(tokens);
        int index = 0;
        for (Token token : uniqueWords) {
            wordToIndex.put(token, index);
            indexToWord.put(index, token);
            index++;
        }
    }

    List<Token> getTokens() {
        return new ArrayList<>(wordToIndex.keySet());
    }
    
    public Integer getIndex(String word) {
        Optional<Token> tokenFound = this.wordToIndex.keySet().stream().filter(token -> token.value().equals(word)).findFirst();
        int index = -1;
        if (tokenFound.isPresent()) {
            index = wordToIndex.get(tokenFound.get());
        }
        return index;
    }
    public Integer getIndex(Token token) {
        return wordToIndex.get(token);
    }
    
    public String getWord(int index) {
        return indexToWord.get(index).value();
    }
    public Token getToken(int index) {
        return indexToWord.get(index);
    }
    
    public int size() {
        return wordToIndex.size();
    }
}
