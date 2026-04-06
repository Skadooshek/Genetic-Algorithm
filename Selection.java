import java.util.*;

public class Selection {
    private static Random random = new Random();
    
    public static Individual[] selectParents(Individual[] population, String selectionType, int tournamentSize) {
        Individual[] parents = new Individual[2];
        
        switch (selectionType) {
            case "Ruletka":
                parents[0] = rouletteSelection(population);
                parents[1] = rouletteSelection(population);
                break;
            case "Turniej":
                parents[0] = tournamentSelection(population, tournamentSize);
                parents[1] = tournamentSelection(population, tournamentSize);
                break;
            case "Rankingowa":
                parents[0] = rankingSelection(population);
                parents[1] = rankingSelection(population);
                break;
            default:
                parents[0] = tournamentSelection(population, 3);
                parents[1] = tournamentSelection(population, 3);
        }
        
        return parents;
    }
    
    private static Individual rouletteSelection(Individual[] population) {
        double totalFitness = 0;
        for (Individual ind : population) {
            totalFitness += ind.fitness;
        }
        
        double randomValue = random.nextDouble() * totalFitness;
        double sum = 0;
        
        for (Individual ind : population) {
            sum += ind.fitness;
            if (sum >= randomValue) {
                return ind;
            }
        }
        return population[0];
    }
    
    private static Individual tournamentSelection(Individual[] population, int tournamentSize) {
        Individual best = null;
        for (int i = 0; i < tournamentSize; i++) {
            Individual candidate = population[random.nextInt(population.length)];
            if (best == null || candidate.fitness > best.fitness) {
                best = candidate;
            }
        }
        return best;
    }
    
    private static Individual rankingSelection(Individual[] population) {
        Individual[] sorted = Arrays.copyOf(population, population.length);
        Arrays.sort(sorted, (a, b) -> Double.compare(b.fitness, a.fitness));
        
        double totalRank = population.length * (population.length + 1) / 2.0;
        double randomValue = random.nextDouble() * totalRank;
        double sum = 0;
        
        for (int i = 0; i < sorted.length; i++) {
            sum += (sorted.length - i);
            if (sum >= randomValue) {
                return sorted[i];
            }
        }
        return sorted[0];
    }
}