package io.nirahtech.fragments.artificialintelligence.tfidf;

import java.util.List;
import java.util.Map;

public class TfIdfTest {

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
