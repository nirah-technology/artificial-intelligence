package io.nirahtech.fragments.artificialintelligence.nlp.word2vec;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import io.nirahtech.fragments.artificialintelligence.nlp.pos.Token;
import io.nirahtech.fragments.artificialintelligence.nlp.pos.Tokenizer;

/**
 * EMpty class
 */
public class Word2Vec {

    private final Vocabulary vocabulary;
    private final Trainer trainer;
    private final Algorithm algorithm;

    public Word2Vec(String sentenceOrWord) {
        final List<Token> tokens = List.of(Tokenizer.tokenize(sentenceOrWord));
        this.vocabulary = new Vocabulary();
        this.vocabulary.buildVocabulary(tokens);
        this.trainer = new Trainer(this.vocabulary);
        this.algorithm = new SkipGramAlgorithm(this.vocabulary);
    }

    public void train(int windowSize, int epochs) {
        int vocabSize = this.vocabulary.size();
        List<double[]> inputList = new ArrayList<>();
        List<double[]> outputList = new ArrayList<>();
        List<String> corpus = new ArrayList<>(this.vocabulary.size());
        // Vous devez remplir le corpus avec les mots du vocabulaire avant de l'utiliser
        for (Token token : this.vocabulary.getTokens()) {
            corpus.add(token.value());
        }

        for (int centerIndex = 0; centerIndex < this.vocabulary.size(); centerIndex++) {
            String centerWord = corpus.get(centerIndex);
            Integer centerWordIndex = this.vocabulary.getIndex(centerWord);
            if (centerWordIndex == null)
                continue;

            int start = Math.max(0, centerIndex - windowSize);
            int end = Math.min(corpus.size(), centerIndex + windowSize + 1);

            for (int contextIndex = start; contextIndex < end; contextIndex++) {
                if (contextIndex == centerIndex)
                    continue;
                String contextWord = corpus.get(contextIndex);
                Integer contextWordIndex = this.vocabulary.getIndex(contextWord);
                if (contextWordIndex == null)
                    continue;

                double[] inputVector = new double[vocabSize];
                inputVector[centerWordIndex] = 1.0;

                double[] outputVector = new double[vocabSize];
                outputVector[contextWordIndex] = 1.0;
                inputList.add(inputVector);
                outputList.add(outputVector);
            }
        }
        double[][] inputs = inputList.toArray(new double[0][]);
        double[][] expectedOutputs = outputList.toArray(new double[0][]);

        trainer.train(inputs, expectedOutputs, epochs);
    }

    public double[] getEmbedding(String word) {
        return this.algorithm.predict(word);
    }

    public static void main(String[] args) {
        String text = "This is a sample text for Word2Vec implementation in Java";
        Word2Vec word2Vec = new Word2Vec(text);
        word2Vec.train(2, 1000);

        double[] embedding = word2Vec.getEmbedding("sample");
        System.out.println("Embedding for 'sample': " + Arrays.toString(embedding));
    }
}