package io.nirahtech.artificialintelligence.tfidf;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TFIDF {

    // Calcule la fréquence des termes (TF) pour une phrase donnée
    public Map<String, Double> computeTermFrequency(final String sentence) {
        Map<String, Double> wordsFrequencies = new HashMap<>();
        if (sentence != null && !sentence.isBlank()) {
            String[] words = sentence.split("\\s+");
            int totalWords = words.length;  // Normalisation

            // Calculer la fréquence des mots directement
            for (String word : words) {
                wordsFrequencies.put(word, wordsFrequencies.getOrDefault(word, 0.0) + 1.0);
            }

            // Normaliser TF en divisant par le nombre total de mots dans la phrase
            final double totalWordsInverse = 1.0 / totalWords;
            wordsFrequencies.replaceAll((word, count) -> count * totalWordsInverse);
        }
        return wordsFrequencies;
    }

    // Calcule l'IDF sur un corpus (ensemble de phrases)
    public Map<String, Double> computeInverseDocumentFrequency(final Collection<String> sentences) {
        Map<String, Integer> documentFrequency = new HashMap<>();
        int totalDocuments = sentences.size();

        // Remplir le DF : pour chaque phrase, comptabiliser les mots distincts
        for (String sentence : sentences) {
            Set<String> uniqueWords = new HashSet<>(Arrays.asList(sentence.split("\\s+")));
            for (String word : uniqueWords) {
                documentFrequency.put(word, documentFrequency.getOrDefault(word, 0) + 1);
            }
        }

        // Calculer l'IDF avec la formule IDF = log(N+1 / df(w) + 1)+1 pour éviter division par 0
        Map<String, Double> inverseDocumentFrequency = new HashMap<>();
        for (Map.Entry<String, Integer> entry : documentFrequency.entrySet()) {
            int df = entry.getValue();
            double idf = Math.log((double) (totalDocuments + 1) / (df + 1)) + 1;
            inverseDocumentFrequency.put(entry.getKey(), idf);
        }

        return inverseDocumentFrequency;
    }

    // Calcule le TF-IDF pour une phrase en utilisant un corpus donné
    public Map<String, Double> computeTFIDF(String sentence, Collection<String> corpus) {
        // Calculer TF et IDF en parallèle
        Map<String, Double> tf = computeTermFrequency(sentence);
        Map<String, Double> idf = computeInverseDocumentFrequency(corpus);
        
        Map<String, Double> tfidf = new HashMap<>();
        
        // Calculer TF-IDF uniquement pour les mots présents dans la phrase
        for (Map.Entry<String, Double> entry : tf.entrySet()) {
            String word = entry.getKey();
            double tfValue = entry.getValue();
            double idfValue = idf.getOrDefault(word, 0.0);
            tfidf.put(word, tfValue * idfValue);
        }
        
        return tfidf;
    }

    public static void main(String[] args) {
        TFIDF tfidf = new TFIDF();
        List<String> corpus = List.of(
            "le chat dort sur le canapé",
            "le chien aboie fort dans la nuit",
            "le chat et le chien sont amis"
        );

        String sentence = "le chat dort sur le canapé";
        Map<String, Double> tfidfResult = tfidf.computeTFIDF(sentence, corpus);

        System.out.println("TF-IDF de la phrase : " + tfidfResult);
    }
}
