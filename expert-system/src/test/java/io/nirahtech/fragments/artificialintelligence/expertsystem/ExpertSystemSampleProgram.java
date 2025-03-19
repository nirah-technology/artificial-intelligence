package io.nirahtech.fragments.artificialintelligence.expertsystem;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Collections;
import java.util.List;

import io.nirahtech.fragments.artificialintelligence.expertsystem.facts.Fact;
import io.nirahtech.fragments.artificialintelligence.expertsystem.utils.Log;

public class ExpertSystemSampleProgram implements UserInterface {

    private static final Log LOGGER = Log.getLogger(ExpertSystemSampleProgram.class);

    public static void main(String[] args) {
        ExpertSystemSampleProgram app = new ExpertSystemSampleProgram();
        app.run();
    }

    public void run() {
        Server server = new Server(8888);
    }

    @Override
    public int askIntegerValue(Question question) {
        System.out.print(question.text());
        try { 
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            return Integer.decode(br.readLine()); 
        } 
        catch (Exception e) { 
            return 0; 
        } 
    }

    @Override
    public boolean askBooleanValue(Question question) {
        try {
            System.out.print(question.text() + " (oui, non)");
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            String res = br.readLine();
            return (res.equals("oui"));
        } 
        catch (IOException e) {
            return false;
        }
    }

    @Override
    public String askStringValue(Question question) {
        System.out.print(question.text());
        try { 
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            return br.readLine(); 
        }
        catch (Exception e) { 
            return null; 
        } 
    }

    @Override
    public float askFloatValue(Question question) {
        System.out.print(question.text());
        try { 
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            return Float.parseFloat(br.readLine()); 
        } 
        catch (Exception e) { 
            return 0; 
        } 
    }

    @Override
    public LocalDateTime askDateTimeValue(Question question) {
        System.out.print(question.text()+ " (YYYY-MM-DD HH:MM:SS)");
        try { 
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            return LocalDateTime.parse(br.readLine()); 
        }
        catch (Exception e) { 
            return null; 
        } 
    }

    @Override
    public LocalDate askDateValue(Question question) {
        System.out.print(question.text()+ " (YYYY-MM-DD)");
        try { 
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            return LocalDate.parse(br.readLine()); 
        }
        catch (Exception e) { 
            return null; 
        } 
    }

    @Override
    public LocalTime askTimeValue(Question question) {
        System.out.print(question.text()+ " (HH:MM:SS)");
        try { 
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            return LocalTime.parse(br.readLine()); 
        }
        catch (Exception e) { 
            return null; 
        } 
    }

    @Override
    public void displayFacts(List<Fact> facts) {
        String res = "Solution(s) trouvée(s) : \n"; 
        Collections.sort(facts, (Fact f1, Fact f2) -> {
            return Integer.compare(f2.getLevel(), f1.getLevel());
        });
        for(Fact f : facts) {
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
