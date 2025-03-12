package io.nirahtech.artificialintelligence.fuzzylogic;

public class SampleProgram {

    private static final String DISTANCE = "distance";
    private static final String LOW = "low";
    private static final String MEDIUM = "medium";
    private static final String HIGH = "high";
    private static final double MIN_DISTANCE = 0.0;
    private static final double MAX_DISTANCE = 500_000.0;

    private static final String SPEED = "speed";
    private static final String VERY_SLOW = "slow";
    private static final String SLOW = "slow";
    private static final String FAST = "fast";
    private static final String VERY_FAST = "very-fast";
    private static final double MIN_SPEED = 0.0;
    private static final double MAX_SPEED = 200.0;
    
    private static final String ZOOM = "zoom";
    private static final String LITTLE = "little";
    private static final String NORMAL = "normal";
    private static final String BIG = "big";
    private static final double MIN_ZOOM = 0.0;
    private static final double MAX_ZOOM = 5.0;
    
    public static void main(String[] args) {
        
        FuzzyController controller = new FuzzyController("GPS");
        
        LinguisticVariable distance = new LinguisticVariable(DISTANCE, MIN_DISTANCE, MAX_DISTANCE);
        distance.add(LOW, new LeftTrapeziusFuzzySet(MIN_DISTANCE, MAX_DISTANCE, 30, 50));
        distance.add(MEDIUM, new TrapeziusFuzzySet(MIN_DISTANCE, MAX_DISTANCE, 40, 50, 100, 150));
        distance.add(HIGH, new RightTrapeziusFuzzySet(MIN_DISTANCE, MAX_DISTANCE, 100, 150));
        controller.addInputVariable(distance);
        
        LinguisticVariable speed = new LinguisticVariable(SPEED, 0, 200);
        speed.add(VERY_SLOW, new LeftTrapeziusFuzzySet(MIN_SPEED, MAX_SPEED, 20, 30));
        speed.add(SLOW, new TrapeziusFuzzySet(MIN_SPEED, MAX_SPEED, 20, 30, 70, 80));
        speed.add(FAST, new TrapeziusFuzzySet(MIN_SPEED, MAX_SPEED, 70, 80, 90, 110));
        speed.add(VERY_FAST, new RightTrapeziusFuzzySet(MIN_DISTANCE, MAX_DISTANCE, 90, 110));
        controller.addInputVariable(speed);
        
        LinguisticVariable zoom = new LinguisticVariable(ZOOM, MIN_ZOOM, MAX_ZOOM);
        zoom.add(LITTLE, new LeftTrapeziusFuzzySet(MIN_ZOOM, MAX_ZOOM, 1, 2));
        zoom.add(NORMAL, new TrapeziusFuzzySet(MIN_ZOOM, MAX_ZOOM, 1, 2, 3, 4));
        zoom.add(BIG, new RightTrapeziusFuzzySet(MIN_ZOOM, MAX_ZOOM, 3, 4));
        controller.setOutputVariable(zoom);

        controller.addRule(String.format("IF %s IS %s AND %s IS %s THEN %s IS %s", DISTANCE, LOW, SPEED, VERY_SLOW, ZOOM, LITTLE));
        controller.addRule(String.format("IF %s IS %s AND %s IS %s THEN %s IS %s", DISTANCE, LOW, SPEED, SLOW, ZOOM, NORMAL));
        controller.addRule(String.format("IF %s IS %s AND %s IS %s THEN %s IS %s", DISTANCE, LOW, SPEED, FAST, ZOOM, BIG));
        controller.addRule(String.format("IF %s IS %s AND %s IS %s THEN %s IS %s", DISTANCE, LOW, SPEED, VERY_FAST, ZOOM, BIG));

        controller.addRule(String.format("IF %s IS %s AND %s IS %s THEN %s IS %s", DISTANCE, MEDIUM, SPEED, VERY_SLOW, ZOOM, LITTLE));
        controller.addRule(String.format("IF %s IS %s AND %s IS %s THEN %s IS %s", DISTANCE, MEDIUM, SPEED, SLOW, ZOOM, NORMAL));
        controller.addRule(String.format("IF %s IS %s AND %s IS %s THEN %s IS %s", DISTANCE, MEDIUM, SPEED, FAST, ZOOM, NORMAL));
        controller.addRule(String.format("IF %s IS %s AND %s IS %s THEN %s IS %s", DISTANCE, MEDIUM, SPEED, VERY_FAST, ZOOM, BIG));
        
        controller.addRule(String.format("IF %s IS %s AND %s IS %s THEN %s IS %s", DISTANCE, HIGH, SPEED, VERY_SLOW, ZOOM, LITTLE));
        controller.addRule(String.format("IF %s IS %s AND %s IS %s THEN %s IS %s", DISTANCE, HIGH, SPEED, SLOW, ZOOM, LITTLE));
        controller.addRule(String.format("IF %s IS %s AND %s IS %s THEN %s IS %s", DISTANCE, HIGH, SPEED, FAST, ZOOM, NORMAL));
        controller.addRule(String.format("IF %s IS %s AND %s IS %s THEN %s IS %s", DISTANCE, HIGH, SPEED, VERY_FAST, ZOOM, BIG));

        controller.addNumericValue(speed, 35);
        controller.addNumericValue(distance, 70);

        double solution = controller.solve();
        System.out.println(solution);
    }
}
