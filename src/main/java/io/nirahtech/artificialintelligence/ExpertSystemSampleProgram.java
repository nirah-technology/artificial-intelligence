package io.nirahtech.artificialintelligence;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import io.nirahtech.artificialintelligence.expertsystem.ExpertSystem;
import io.nirahtech.artificialintelligence.expertsystem.Rule;
import io.nirahtech.artificialintelligence.expertsystem.UserInterface;
import io.nirahtech.artificialintelligence.expertsystem.facts.Fact;

public class ExpertSystemSampleProgram implements UserInterface {

    public static void main(String[] args) {
        ExpertSystemSampleProgram app = new ExpertSystemSampleProgram();
        app.Run();
    }

    public void Run() {
        System.out.println("** Création du moteur **");
        ExpertSystem expertSystem = new ExpertSystem(this);
        
        // Ajout des règles
        System.out.println("** Ajout des règles **");
        expertSystem.addRule("R1 : IF (Ordre=3(Quel est l'ordre?)) THEN Triangle");
        expertSystem.addRule("R2 : IF (Triangle AND Angle Droit(La figure a-t-elle au moins un angle droit ?)) THEN Triangle Rectangle");
        expertSystem.addRule("R3 : IF (Triangle AND Cotes Egaux=2(Combien la figure a-t-elle de côtés égaux ?)) THEN Triangle Isocèle"); 
        expertSystem.addRule("R4 : IF (Triangle Rectangle AND Triangle Isocèle) THEN Triangle Rectangle Isocèle"); 
        expertSystem.addRule("R5 : IF (Triangle AND Cotes Egaux=3(Combien la figure a-t-elle de côtés égaux ?)) THEN Triangle Equilateral"); 
        expertSystem.addRule("R6 : IF (Ordre=4(Quel est l'ordre ?)) THEN Quadrilatère"); 
        expertSystem.addRule("R7 : IF (Quadrilatère AND Cotes Paralleles=2(Combien y a-t-il de côtés parallèles entre eux - 0, 2 ou 4)) THEN Trapeze"); 
        expertSystem.addRule("R8 : IF (Quadrilatère AND Cotes Paralleles=4(Combien y a-t-il de côtés parallèles entre eux - 0, 2 ou 4)) THEN Parallélogramme"); 
        expertSystem.addRule("R9 : IF (Parallélogramme AND Angle Droit(La figure a-t-elle au moins un angle droit ?)) THEN Rectangle"); 
        expertSystem.addRule("R10 : IF (Parallélogramme AND Cotes Egaux=4(Combien la figure a-t-elle de côtés égaux ?)) THEN Losange"); 
        expertSystem.addRule("R11 : IF (Rectangle AND Losange THEN Carré"); 
         
        // Résolution
        System.out.println("\n** Résolution **");
        expertSystem.resolve();
    }

    @Override
    public int askIntegerValue(String question) {
        System.out.println(question);
        try { 
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            return Integer.decode(br.readLine()); 
        } 
        catch (Exception e) { 
            return 0; 
        } 
    }

    @Override
    public boolean askBooleanValue(String question) {
        try {
            System.out.println(question + " (oui, non)");
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            String res = br.readLine();
            return (res.equals("oui"));
        } 
        catch (IOException e) {
            return false;
        }
    }

    @Override
    public String askStringValue(String question) {
        System.out.println(question);
        try { 
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            return br.readLine(); 
        }
        catch (Exception e) { 
            return null; 
        } 
    }

    @Override
    public float askFloatValue(String question) {
        System.out.println(question);
        try { 
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            return Float.parseFloat(br.readLine()); 
        } 
        catch (Exception e) { 
            return 0; 
        } 
    }

    @Override
    public LocalDateTime askDateTimeValue(String question) {
        System.out.println(question+ " (YYYY-MM-DD HH:MM:SS, YYYY-MM-DD, HH:MM:SS)");
        try { 
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            return LocalDateTime.parse(br.readLine()); 
        }
        catch (Exception e) { 
            return null; 
        } 
    }


    @Override
    public void displayFacts(List<Fact<?>> facts) {
        String res = "Solution(s) trouvée(s) : \n"; 
        Collections.sort(facts, (Fact<?> f1, Fact<?> f2) -> {
            return Integer.compare(f2.getLevel(), f1.getLevel());
        });
        for(Fact<?> f : facts) {
            if (f.getLevel() != 0) {
                res += f.toString() + "\n";
            }
        }
        System.out.println(res);
    }

    @Override
    public void displayRules(List<Rule> rules) {
        String res = "";
        for(Rule r : rules) {
            res += r.toString() + "\n";
        }
        System.out.println(res);
    }
}
