import java.util.*;

public class SurvivorSelection {
    
    public static Individual[] selectSurvivors(Individual[] oldPopulation, Individual[] offspring, int populationSize) {
        Individual[] combined = new Individual[oldPopulation.length + offspring.length];
        System.arraycopy(oldPopulation, 0, combined, 0, oldPopulation.length);
        System.arraycopy(offspring, 0, combined, oldPopulation.length, offspring.length);
        
        Arrays.sort(combined, (a, b) -> Double.compare(b.fitness, a.fitness));
        
        Individual[] newPopulation = new Individual[populationSize];
        System.arraycopy(combined, 0, newPopulation, 0, populationSize);
        
        return newPopulation;
    }
}