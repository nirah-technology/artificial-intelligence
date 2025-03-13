package io.nirahtech.artificialintelligence;

import java.io.FileInputStream;
import java.util.logging.LogManager;
import java.util.logging.Logger;

import io.nirahtech.artificialintelligence.fuzzylogic.FuzzyLogicSystem;
import io.nirahtech.artificialintelligence.fuzzylogic.LeftTrapeziusFuzzySet;
import io.nirahtech.artificialintelligence.fuzzylogic.RightTrapeziusFuzzySet;
import io.nirahtech.artificialintelligence.fuzzylogic.TrapeziusFuzzySet;


public class FuzzyLogicSampleProgram {
    private static final Logger LOGGER = Logger.getLogger(FuzzyLogicSampleProgram.class.getName());

    private static final String DISTANCE = "distance";
    private static final String LOW = "low";
    private static final String MEDIUM = "medium";
    private static final String HIGH = "high";
    private static final double MIN_DISTANCE = 0.0;
    private static final double MAX_DISTANCE = 500_000.0;

    private static final String SPEED = "speed";
    private static final String VERY_SLOW = "very-slow";
    private static final String SLOW = "slow";
    private static final String FAST = "fast";
    private static final String VERY_FAST = "very-fast";
    private static final double MIN_SPEED = 0.0;
    private static final double MAX_SPEED = 200.0;
    
    private static final String ZOOM = "zoom";
    private static final String SMALL = "small";
    private static final String NORMAL = "normal";
    private static final String BIG = "big";
    private static final double MIN_ZOOM = 0.0;
    private static final double MAX_ZOOM = 5.0;
    
    public static void main(String[] args) {

        try {
            // Charger manuellement la configuration du fichier
            LogManager.getLogManager().readConfiguration(new FileInputStream("src/main/resources/logging.properties"));
        } catch (Exception e) {
            e.printStackTrace();
        }

        FuzzyLogicSystem fuzzySystem = FuzzyLogicSystem.create("GPS");
        fuzzySystem.addInputVariable(DISTANCE, MIN_DISTANCE, MAX_DISTANCE);
        fuzzySystem.addScopedValueToInputVariable(DISTANCE, LOW, new LeftTrapeziusFuzzySet(0, 500000, 30, 50));
        fuzzySystem.addScopedValueToInputVariable(DISTANCE, MEDIUM, new TrapeziusFuzzySet(0, 500000, 40, 50, 100, 150));
        fuzzySystem.addScopedValueToInputVariable(DISTANCE, HIGH, new RightTrapeziusFuzzySet(0, 500000, 100, 150));

        fuzzySystem.addInputVariable(SPEED, MIN_SPEED, MAX_SPEED);
        fuzzySystem.addScopedValueToInputVariable(SPEED, VERY_SLOW, new LeftTrapeziusFuzzySet(0, 200, 20, 30));
        fuzzySystem.addScopedValueToInputVariable(SPEED, SLOW, new TrapeziusFuzzySet(0, 200, 20, 30, 70, 80));
        fuzzySystem.addScopedValueToInputVariable(SPEED, FAST, new TrapeziusFuzzySet(0, 200, 70, 80, 90, 110));
        fuzzySystem.addScopedValueToInputVariable(SPEED, VERY_FAST, new RightTrapeziusFuzzySet(0, 200, 90, 110));

        fuzzySystem.setOutputVariable(ZOOM, MIN_ZOOM, MAX_ZOOM);
        fuzzySystem.addScopedValueToOutputVariable(ZOOM, SMALL, new LeftTrapeziusFuzzySet(0, 5, 1, 2));
        fuzzySystem.addScopedValueToOutputVariable(ZOOM, NORMAL, new TrapeziusFuzzySet(0, 5, 1, 2, 3, 4));
        fuzzySystem.addScopedValueToOutputVariable(ZOOM, BIG, new RightTrapeziusFuzzySet(0, 5, 3, 4));

        fuzzySystem.addRule(String.format("IF %s IS %s THEN %s IS %s", DISTANCE, HIGH, ZOOM, SMALL)); 
        fuzzySystem.addRule(String.format("IF %s IS %s AND %s IS %s THEN %s IS %s", DISTANCE, LOW, SPEED, VERY_SLOW, ZOOM, NORMAL));
        fuzzySystem.addRule(String.format("IF %s IS %s AND %s IS %s THEN %s IS %s", DISTANCE, LOW, SPEED, SLOW, ZOOM, NORMAL));
        fuzzySystem.addRule(String.format("IF %s IS %s AND %s IS %s THEN %s IS %s", DISTANCE, LOW, SPEED, FAST, ZOOM, BIG));
        fuzzySystem.addRule(String.format("IF %s IS %s AND %s IS %s THEN %s IS %s", DISTANCE, LOW, SPEED, VERY_FAST, ZOOM, BIG)); 
        fuzzySystem.addRule(String.format("IF %s IS %s AND %s IS %s THEN %s IS %s", DISTANCE, MEDIUM, SPEED, VERY_SLOW, ZOOM, SMALL)); 
        fuzzySystem.addRule(String.format("IF %s IS %s AND %s IS %s THEN %s IS %s", DISTANCE, MEDIUM, SPEED, SLOW, ZOOM, NORMAL)); 
        fuzzySystem.addRule(String.format("IF %s IS %s AND %s IS %s THEN %s IS %s", DISTANCE, MEDIUM, SPEED, FAST, ZOOM, NORMAL)); 
        fuzzySystem.addRule(String.format("IF %s IS %s AND %s IS %s THEN %s IS %s", DISTANCE, MEDIUM, SPEED, VERY_FAST, ZOOM, BIG)); 

        fuzzySystem.addNumericValueToResolve(DISTANCE, 160);
        fuzzySystem.addNumericValueToResolve(SPEED, 45);

        System.out.println(fuzzySystem.resolve());

    }
}
