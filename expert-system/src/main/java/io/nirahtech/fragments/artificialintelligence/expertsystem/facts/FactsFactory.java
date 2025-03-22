package io.nirahtech.fragments.artificialintelligence.expertsystem.facts;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import io.nirahtech.fragments.artificialintelligence.expertsystem.ExpertSystemUserInterface;
import io.nirahtech.fragments.artificialintelligence.expertsystem.InferenceEngine;
import io.nirahtech.fragments.artificialintelligence.expertsystem.Question;

/**
 * La classe {@code FactsFactory} fournit des méthodes pour créer des objets {@link Fact} à partir
 * de différentes sources, notamment à partir de chaînes de caractères formatées ou en interrogeant un moteur d'inférence.
 * 
 * Elle permet de créer des faits de types variés (entiers, flottants, booléens, chaînes de caractères, dates) selon les besoins
 * du système expert. La méthode de création prend en compte le type de fait et son format pour générer l'objet correspondant.
 * 
 * <p>Cette classe utilise des expressions régulières pour analyser et convertir les chaînes de caractères en objets de type {@link Fact}.
 * Elle repose également sur un moteur d'inférence ({@link InferenceEngine}) pour générer des faits dynamiquement en fonction des questions
 * posées à l'utilisateur.</p>
 * 
 * @see Fact
 * @see IntegerFact
 * @see BooleanFact
 * @see FloatFact
 * @see StringFact
 * @see DateTimeFact
 * @see InferenceEngine
 * 
 * @author VotreNom
 * @version 1.0
 */
public final class FactsFactory {

    /**
     * Le motif de l'expression régulière utilisé pour analyser les chaînes de caractères représentant des faits.
     * Il permet d'extraire le nom, la valeur et la question associée au fait.
     */
    private static final Pattern FACT_PATTERN = Pattern.compile("([^(=]+)(?:=([^()]+))?(?:\\(([^)]+)\\))?");
    
    /**
     * Le format de date utilisé pour analyser les chaînes représentant des dates et heures.
     */
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Constructeur privé pour empêcher l'instanciation de la classe {@code FactsFactory}.
     * Cette classe ne doit être utilisée que par ses méthodes statiques.
     */
    private FactsFactory() {

    }

    /**
     * Crée un fait à partir d'un objet de type {@link Fact}. Cette méthode utilise l'objet {@link InferenceEngine}
     * pour créer un fait du type spécifique en fonction de la classe de l'objet passé en paramètre.
     * 
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * @param fact L'objet {@link Fact} à utiliser pour créer un nouveau fait.
     * @param inferenceEngine Le moteur d'inférence utilisé pour générer dynamiquement les valeurs.
     * @return Un nouvel objet {@link Fact} du type approprié, ou {@code null} si le type de fait n'est pas reconnu.
     */
    public static final Fact createFact(ExpertSystemUserInterface userInterface, Fact fact, InferenceEngine inferenceEngine) {
        Fact newFact = null;
        try {
            Class<?> classe = fact.getClass();
            if (classe.equals(Class.forName(IntegerFact.class.getName()))) {
                newFact = createIntegerFact(userInterface, fact, inferenceEngine);
            }
            else if (classe.equals(Class.forName(BooleanFact.class.getName()))) {
                newFact = createBooleanFact(userInterface, fact, inferenceEngine);
            }
            else if (classe.equals(Class.forName(Float.class.getName()))) {
                newFact = createFloatFact(userInterface, fact, inferenceEngine);
            }
            else if (classe.equals(Class.forName(StringFact.class.getName()))) {
                newFact = createStringFact(userInterface, fact, inferenceEngine);
            }
            else if (classe.equals(Class.forName(DateTimeFact.class.getName()))) {
                newFact = createDateTimeFact(userInterface, fact, inferenceEngine);
            }
            else if (classe.equals(Class.forName(DateFact.class.getName()))) {
                newFact = createDateFact(userInterface, fact, inferenceEngine);
            }
            else if (classe.equals(Class.forName(TimeFact.class.getName()))) {
                newFact = createTimeFact(userInterface, fact, inferenceEngine);
            }
            else {
                newFact = null;
            }
        } catch (ClassNotFoundException ex) {
            newFact = null;
        }
        return newFact;
    }

    /**
     * Crée un fait à partir d'une chaîne de caractères représentant un fait sous forme textuelle.
     * La chaîne doit être dans le format suivant : "Nom=Valeur (Question)".
     * 
     * @param factAsStringFormat La chaîne de caractères représentant le fait à créer.
     * @return Un objet {@link Fact} correspondant à la chaîne de caractères, ou {@code null} si le format est invalide.
     */
    public static Fact createFact(String factAsStringFormat) {
        factAsStringFormat = factAsStringFormat.trim();
        
        if (factAsStringFormat.isEmpty()) {
            return null; // Éviter les erreurs sur des entrées vides
        }
        
        Matcher matcher = FACT_PATTERN.matcher(factAsStringFormat);
        
        if (matcher.find()) {
            String name = matcher.group(1).trim().replaceAll("[\\(\\)\\[\\]]", "");
            String valueStr = matcher.group(2);
            String questionAsString = matcher.group(3);
            Question question = null;
            if (Objects.nonNull(questionAsString)) {
                question = Question.of(questionAsString);
            }
            
            if (valueStr != null) {
                valueStr = valueStr.trim();
                
                try {
                    if (valueStr.matches("-?\\d+")) {
                        return new IntegerFact(name, Integer.parseInt(valueStr), 0, question);
                    } else if (valueStr.matches("-?\\d+\\.\\d+")) {
                        return new FloatFact(name, Float.parseFloat(valueStr), 0, question);
                    } else if (valueStr.equalsIgnoreCase("true") || valueStr.equalsIgnoreCase("false")) {
                        return new BooleanFact(name, Boolean.parseBoolean(valueStr), 0, question);
                    } else if (valueStr.matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}")) {
                        LocalDateTime dateTime = LocalDateTime.parse(valueStr, DATE_FORMATTER);
                        return new DateTimeFact(name, dateTime, 0, question);
                    } else if (valueStr.matches("\\d{4}-\\d{2}-\\d{2}")) {
                        LocalDate dateTime = LocalDate.parse(valueStr, DATE_FORMATTER);
                        return new DateFact(name, dateTime, 0, question);
                    } else if (valueStr.matches("\\d{2}:\\d{2}:\\d{2}")) {
                        LocalTime dateTime = LocalTime.parse(valueStr, DATE_FORMATTER);
                        return new TimeFact(name, dateTime, 0, question);
                    } else {
                        return new StringFact(name, valueStr, 0, question);
                    }
                } catch (NumberFormatException | DateTimeParseException e) {
                    return null; // Erreur dans le format des données
                }
            }
            
            return new BooleanFact(name, true, 0, question); // Cas où il n'y a pas de valeur explicitement définie
        }
        
        return null; // Format invalide
    }
    
    /**
     * Crée un fait de type {@link IntegerFact} en interrogeant le moteur d'inférence.
     * 
     * @param fact L'objet {@link Fact} de type entier à créer.
     * @param inferenceEngine Le moteur d'inférence utilisé pour poser la question et obtenir la valeur.
     * @return Un nouvel objet {@link IntegerFact} avec la valeur obtenue.
     */
    private static final Fact createIntegerFact(ExpertSystemUserInterface userInterface, Fact fact, InferenceEngine inferenceEngine) {
        int valeur = inferenceEngine.askIntegerValue(userInterface, fact.getQuestion());
        return new IntegerFact(fact.getName(), valeur, 0, null);
    }

    /**
     * Crée un fait de type {@link BooleanFact} en interrogeant le moteur d'inférence.
     * 
     * @param fact L'objet {@link Fact} de type booléen à créer.
     * @param inferenceEngine Le moteur d'inférence utilisé pour poser la question et obtenir la valeur.
     * @return Un nouvel objet {@link BooleanFact} avec la valeur obtenue.
     */
    private static final Fact createBooleanFact(ExpertSystemUserInterface userInterface, Fact fact, InferenceEngine inferenceEngine) {
        Boolean valeur = inferenceEngine.askBooleanValue(userInterface, fact.getQuestion());
        return new BooleanFact(fact.getName(), valeur, 0, null);
    }

    /**
     * Crée un fait de type {@link FloatFact} en interrogeant le moteur d'inférence.
     * 
     * @param fact L'objet {@link Fact} de type flottant à créer.
     * @param inferenceEngine Le moteur d'inférence utilisé pour poser la question et obtenir la valeur.
     * @return Un nouvel objet {@link FloatFact} avec la valeur obtenue.
     */
    private static final Fact createFloatFact(ExpertSystemUserInterface userInterface, Fact fact, InferenceEngine inferenceEngine) {
        Float valeur = inferenceEngine.askFloatValue(userInterface, fact.getQuestion());
        return new FloatFact(fact.getName(), valeur, 0, null);
    }

    /**
     * Crée un fait de type {@link StringFact} en interrogeant le moteur d'inférence.
     * 
     * @param fact L'objet {@link Fact} de type chaîne de caractères à créer.
     * @param inferenceEngine Le moteur d'inférence utilisé pour poser la question et obtenir la valeur.
     * @return Un nouvel objet {@link StringFact} avec la valeur obtenue.
     */
    private static final Fact createStringFact(ExpertSystemUserInterface userInterface, Fact fact, InferenceEngine inferenceEngine) {
        String valeur = inferenceEngine.askStringValue(userInterface, fact.getQuestion());
        return new StringFact(fact.getName(), valeur, 0, null);
    }

    /**
     * Crée un fait de type {@link DateTimeFact} en interrogeant le moteur d'inférence.
     * 
     * @param fact L'objet {@link Fact} de type DateTime à créer.
     * @param inferenceEngine Le moteur d'inférence utilisé pour poser la question et obtenir la valeur.
     * @return Un nouvel objet {@link DateTimeFact} avec la valeur obtenue.
     */
    private static final Fact createDateTimeFact(ExpertSystemUserInterface userInterface, Fact fact, InferenceEngine inferenceEngine) {
        LocalDateTime valeur = inferenceEngine.askDateTimeValue(userInterface, fact.getQuestion());
        return new DateTimeFact(fact.getName(), valeur, 0, null);
    }

    /**
     * Crée un fait de type {@link DateTimeFact} en interrogeant le moteur d'inférence.
     * 
     * @param fact L'objet {@link Fact} de type DateTime à créer.
     * @param inferenceEngine Le moteur d'inférence utilisé pour poser la question et obtenir la valeur.
     * @return Un nouvel objet {@link DateTimeFact} avec la valeur obtenue.
     */
    private static final Fact createDateFact(ExpertSystemUserInterface userInterface, Fact fact, InferenceEngine inferenceEngine) {
        LocalDate valeur = inferenceEngine.askDateValue(userInterface, fact.getQuestion());
        return new DateFact(fact.getName(), valeur, 0, null);
    }

    /**
     * Crée un fait de type {@link DateTimeFact} en interrogeant le moteur d'inférence.
     * 
     * @param fact L'objet {@link Fact} de type DateTime à créer.
     * @param inferenceEngine Le moteur d'inférence utilisé pour poser la question et obtenir la valeur.
     * @return Un nouvel objet {@link DateTimeFact} avec la valeur obtenue.
     */
    private static final Fact createTimeFact(ExpertSystemUserInterface userInterface, Fact fact, InferenceEngine inferenceEngine) {
        LocalTime valeur = inferenceEngine.askTimeValue(userInterface, fact.getQuestion());
        return new TimeFact(fact.getName(), valeur, 0, null);
    }
}
