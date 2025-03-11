package io.nirahtech.artificialintelligence.neuronalnetwork.transformers;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Tokenizer {

    private static Tokenizer instance;

    public static Tokenizer getInstance() {
        if (instance == null) {
            instance = new Tokenizer();
        }
        return instance;
    }


    private Map<String, Integer> vocab;
    private Map<Integer, String> reverseVocab; // To get the word for an id.
    private static final String VOCAB_FILE_PATH = "/words-en.txt"; // Path to your vocabulary file

    private Tokenizer() {
        this.vocab = new HashMap<>();
        this.reverseVocab = new HashMap<>();
        // Add special tokens if they are not in the file
        addSpecialToken("[PAD]"); // 0
        addSpecialToken("[UNK]"); // 1
        addSpecialToken("[CLS]"); // 2
        addSpecialToken("[SEP]"); // 3
        addSpecialToken("[MASK]"); // 4
        loadVocabularyFromFile();
    }

    private void addSpecialToken(String token) {
        if (!vocab.containsKey(token)) {
            int nextId = vocab.size();
            vocab.put(token, nextId);
            reverseVocab.put(nextId, token);
        }
    }

    private void addToken(String token) {
        int nextId = vocab.size();
        vocab.put(token, nextId);
        reverseVocab.put(nextId, token);
    }

    private void loadVocabularyFromFile() {
        InputStream inputStream = getClass().getResourceAsStream(VOCAB_FILE_PATH);
        if (inputStream == null) {
            throw new IllegalStateException("Vocabulary file not found: " + VOCAB_FILE_PATH);
        }
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = reader.readLine()) != null) {
                addToken(line.trim());
            }
        } catch (IOException e) {
            throw new RuntimeException("Error loading vocabulary from file: " + VOCAB_FILE_PATH, e);
        }
    }

    public int[] tokenize(String sentence) {
        List<Integer> tokenIds = new ArrayList<>();
        String[] words = sentence.split("\\s+"); // Tokenization with any whitespace
        for (String word : words) {
            tokenIds.addAll(tokenizeWord(word));
        }
        return tokenIds.stream().mapToInt(i -> i).toArray();
    }

    private List<Integer> tokenizeWord(String word) {
        List<Integer> tokenIds = new ArrayList<>();
        // check if the word is in the vocab.
        if (vocab.containsKey(word)) {
            tokenIds.add(vocab.get(word));
        } else {
            tokenIds.add(vocab.get("[UNK]"));
            /*
            // If the word is not in the vocab, we tokenizes with a group of 3 character. (subword)
             int n = word.length();
            for (int i = 0; i < n; i++) {
                int size = Math.min(3, n - i); // We only take 3 characters if possible.
                String subword = word.substring(i, i + size);
                if (vocab.containsKey(subword)) {
                    tokenIds.add(vocab.get(subword));
                } else {
                    tokenIds.add(vocab.get("[UNK]"));
                }
            }*/

        }
        return tokenIds;
    }

    public String detokenize(int[] tokenIds) {
        StringBuilder sentence = new StringBuilder();
        for (int tokenId : tokenIds) {
            String token = getTokenById(tokenId);
            if (!"[PAD]".equals(token) && !"[CLS]".equals(token) && !"[SEP]".equals(token) && !"[UNK]".equals(token) && !"[MASK]".equals(token))
                sentence.append(token).append(" ");
        }
        return sentence.toString().trim();
    }

    public String getTokenById(int id) {
        return reverseVocab.getOrDefault(id, "[UNK]"); // Retourner [UNK] si l'id n'est pas trouvé
    }

    public int getVocabSize() {
        return vocab.size();
    }
}
