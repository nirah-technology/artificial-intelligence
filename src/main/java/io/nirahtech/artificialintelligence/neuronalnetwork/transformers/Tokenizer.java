package io.nirahtech.artificialintelligence.neuronalnetwork.transformers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Tokenizer {

    private Map<String, Integer> vocab;

    // Exemple simplifié de vocabulaire WordPiece
    public Tokenizer() {
        this.vocab = new HashMap<>();
        // Ajout d'un vocabulaire fictif (normalement, tu charge un vocabulaire préexistant)
        vocab.put("[PAD]", 0);
        vocab.put("[UNK]", 1);
        vocab.put("[CLS]", 2);
        vocab.put("[SEP]", 3);
        vocab.put("[MASK]", 4);
        vocab.put("hello", 5);
        vocab.put("world", 6);
        vocab.put("##lo", 7); // Exemple de sous-mot WordPiece
        vocab.put("##ld", 8); // Exemple de sous-mot WordPiece
        vocab.put("the", 9);
        vocab.put("cat", 10);
        vocab.put("dog", 11);
        vocab.put("is", 12);
        vocab.put("on", 13);
        vocab.put("mat", 14);
    }

    public int[] tokenize(String sentence) {
        List<Integer> tokenIds = new ArrayList<>();
        String[] tokens = sentence.split(" "); // Tokenisation simple pour l'exemple
        for (String token : tokens) {
            if (vocab.containsKey(token)) {
                tokenIds.add(vocab.get(token));
            } else {
                tokenIds.add(vocab.get("[UNK]")); // Utiliser [UNK] pour les mots non trouvés
            }
        }
        return tokenIds.stream().mapToInt(i -> i).toArray();
    }

    public String detokenize(int[] tokenIds) {
        StringBuilder sentence = new StringBuilder();
        for (int tokenId : tokenIds) {
            String token = getTokenById(tokenId);
            sentence.append(token).append(" ");
        }
        return sentence.toString().trim();
    }

    public String getTokenById(int id) {
        for (Map.Entry<String, Integer> entry : vocab.entrySet()) {
            if (entry.getValue() == id) {
                return entry.getKey();
            }
        }
        return "[UNK]"; // Retourner [UNK] si l'id n'est pas trouvé
    }

    public int getVocabSize() {
        return vocab.size();
    }
}
