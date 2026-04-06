import java.util.*;

public class Crossover {
    private static Random random = new Random();
    
    public static void setSeed(long seed) {
        random = new Random(seed);
    }
    
    public static Individual[] crossover(Individual parent1, Individual parent2, String crossoverType, double crossoverProb) {
        Individual[] offspring = new Individual[2];
        
        if (random.nextDouble() <= crossoverProb) {
            switch (crossoverType) {
                case "Jednopunktowe":
                    return onePointCrossover(parent1, parent2);
                case "Dwupunktowe":
                    return twoPointCrossover(parent1, parent2);
                case "Jednorodne":
                    return uniformCrossover(parent1, parent2);
                default:
                    return onePointCrossover(parent1, parent2);
            }
        } else {
            offspring[0] = parent1.copy();
            offspring[1] = parent2.copy();
            return offspring;
        }
    }
    
    private static Individual[] onePointCrossover(Individual parent1, Individual parent2) {
        int length = parent1.getLength();
        int point = random.nextInt(length);
        
        boolean[] child1 = new boolean[length];
        boolean[] child2 = new boolean[length];
        
        for (int i = 0; i < length; i++) {
            if (i < point) {
                child1[i] = parent1.chromosom[i];
                child2[i] = parent2.chromosom[i];
            } else {
                child1[i] = parent2.chromosom[i];
                child2[i] = parent1.chromosom[i];
            }
        }
        
        return new Individual[]{new Individual(child1), new Individual(child2)};
    }
    
    private static Individual[] twoPointCrossover(Individual parent1, Individual parent2) {
        int length = parent1.getLength();
        int point1 = random.nextInt(length);
        int point2 = random.nextInt(length);
        
        if (point1 > point2) {
            int temp = point1;
            point1 = point2;
            point2 = temp;
        }
        
        boolean[] child1 = new boolean[length];
        boolean[] child2 = new boolean[length];
        
        for (int i = 0; i < length; i++) {
            if (i < point1 || i >= point2) {
                child1[i] = parent1.chromosom[i];
                child2[i] = parent2.chromosom[i];
            } else {
                child1[i] = parent2.chromosom[i];
                child2[i] = parent1.chromosom[i];
            }
        }
        
        return new Individual[]{new Individual(child1), new Individual(child2)};
    }
    
    private static Individual[] uniformCrossover(Individual parent1, Individual parent2) {
        int length = parent1.getLength();
        boolean[] child1 = new boolean[length];
        boolean[] child2 = new boolean[length];
        
        for (int i = 0; i < length; i++) {
            if (random.nextBoolean()) {
                child1[i] = parent1.chromosom[i];
                child2[i] = parent2.chromosom[i];
            } else {
                child1[i] = parent2.chromosom[i];
                child2[i] = parent1.chromosom[i];
            }
        }
        
        return new Individual[]{new Individual(child1), new Individual(child2)};
    }
}