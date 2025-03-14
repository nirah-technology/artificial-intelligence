package io.nirahtech.fragments.artificialintelligence.genetic;

import java.util.Random;

public class Settings {


    // Paramètres sur la population et les individus
    public int totalEntities = 20;
    public int totalGenesForAnEntity = 10;
    
    // Critères d'arrêt
    public int maxGenerations = 50;
    public double minFitness = 0.0;
    
    // Taux des opérateurs
    public double mutationRate = 0.1;
    public double addGeneRate = 0.2;
    public double lostGeneRate = 0.1;
    public double crossoverRate = 0.6;
    
    // Générateur aléatoire
    public final Random random = new Random();

    public Settings() { }
}