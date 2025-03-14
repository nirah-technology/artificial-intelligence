package io.nirahtech.fragments.artificialintelligence.tfidf;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * La classe {@link TFIDF} fournit des méthodes pour calculer la fréquence des termes (TF), la fréquence inverse des documents (IDF),
 * et le score TF-IDF pour une phrase donnée en utilisant un corpus de documents.
 *
 * <p>Les scores TF-IDF sont utilisés pour évaluer l'importance d'un mot dans une phrase ou un document par rapport à un corpus entier,
 * en tenant compte à la fois de sa fréquence dans le document (TF) et de sa rareté dans le corpus (IDF).</p>
 *
 * <p>Les méthodes principales sont {@link TFIDF#computeTermFrequency(String)}, {@link TFIDF#computeInverseDocumentFrequency(Collection)} et 
 * {@link TFIDF#computeTFIDF(String, Collection)} qui permettent respectivement de calculer la fréquence des termes, la fréquence inverse des documents,
 * et le score TF-IDF.</p>
 *
 * Exemple d'utilisation :
 * <pre>
 * TFIDF tfidf = new TFIDF();
 * String sentence = "Le chat mange rapidement";
 * Collection&lt;String> corpus = Arrays.asList("Le chat mange", "Le chat dort", "Le chien court");
 * Map&lt;String, Double> tfidfScores = tfidf.computeTFIDF(sentence, corpus);
 * tfidfScores.forEach((word, score) -> System.out.println(word + ": " + score));
 * </pre>
 */
public final class TFIDF {

    /**
     * Constructeur de la classe {@link TFIDF}.
     * Le constructeur ne prend aucun paramètre et ne fait rien de spécifique.
     */
    public TFIDF() {}

    /**
     * Calcule la fréquence des termes (TF) pour une phrase donnée.
     * La fréquence des termes est normalisée par le nombre total de mots dans la phrase.
     *
     * @param sentence La phrase pour laquelle on veut calculer la fréquence des termes.
     * @return Une map contenant les mots de la phrase et leur fréquence (TF).
     */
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

    /**
     * Calcule la fréquence inverse des documents (IDF) sur un corpus (ensemble de phrases).
     * L'IDF mesure l'importance d'un mot dans l'ensemble du corpus.
     *
     * @param sentences Le corpus sous forme de collection de phrases.
     * @return Une map contenant les mots du corpus et leur fréquence inverse des documents (IDF).
     */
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

    /**
     * Calcule le score TF-IDF pour une phrase donnée, en utilisant un corpus.
     * Le score TF-IDF est calculé pour chaque mot dans la phrase en multipliant la fréquence des termes (TF)
     * par la fréquence inverse des documents (IDF).
     *
     * @param sentence La phrase pour laquelle on veut calculer les scores TF-IDF.
     * @param corpus Le corpus utilisé pour calculer les IDF.
     * @return Une map contenant les mots de la phrase et leur score TF-IDF.
     */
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

}
