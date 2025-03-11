package io.nirahtech.artificialintelligence.neuronalnetwork.transformers.bert;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import io.nirahtech.artificialintelligence.neuronalnetwork.transformers.Tokenizer;

public class Masking {

    private static final double MASKING_PROBABILITY = 0.15; // 15% des tokens seront masqués

    public static MaskedToken maskTokens(int[] input, Tokenizer tokenizer) {
        Random random = new Random();
        int[] maskedInput = input.clone();
        List<Integer> maskedTokens = new ArrayList<>();
        List<Integer> maskedTokenPositions = new ArrayList<>();

        // Choisir aléatoirement certains tokens à masquer
        for (int i = 0; i < maskedInput.length; i++) {
            if (random.nextDouble() < MASKING_PROBABILITY) {
                maskedTokens.add(maskedInput[i]);
                maskedTokenPositions.add(i);
                maskedInput[i] = tokenizer.tokenize("[MASK]")[0]; // Remplacer par [MASK]
            }
        }

        return new MaskedToken(maskedInput, maskedTokens, maskedTokenPositions);
    }

    public static class MaskedToken {
        public final int[] maskedTokens;
        public final List<Integer> labels;
        public final List<Integer> positions;

        public MaskedToken(int[] maskedTokens, List<Integer> labels, List<Integer> positions) {
            this.maskedTokens = maskedTokens;
            this.labels = labels;
            this.positions = positions;
        }
    }
}
