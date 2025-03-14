package io.nirahtech.fragments.artificialintelligence.metaheuristic;

// Algorithme générique
public abstract class Algorithm {
    private Problem problem;
    private UserInterface userInterface;
    
    public void resolve(Problem problem, UserInterface userInterface) {
        this.problem = problem;
        this.userInterface = userInterface;
    }
    
    protected abstract void sendResult();
}
