import java.util.*;

public class Mutation {
    private static Random random = new Random();
    
    public static void setSeed(long seed) {
        random = new Random(seed);
    }
    
    public static void mutate(Individual individual, String mutationType, double mutationProb) {
        for (int i = 0; i < individual.getLength(); i++) {
            if (random.nextDouble() <= mutationProb) {
                switch (mutationType) {
                    case "Flip bitu":
                        flipBit(individual, i);
                        break;
                    case "Reset losowy":
                        resetRandom(individual, i);
                        break;
                    case "Zamiana genów":
                        swapGenes(individual);
                        break;
                }
            }
        }
    }
    
    private static void flipBit(Individual individual, int position) {
        individual.chromosom[position] = !individual.chromosom[position];
    }
    
    private static void resetRandom(Individual individual, int position) {
        individual.chromosom[position] = random.nextBoolean();
    }
    
    private static void swapGenes(Individual individual) {
        int pos1 = random.nextInt(individual.getLength());
        int pos2 = random.nextInt(individual.getLength());
        
        boolean temp = individual.chromosom[pos1];
        individual.chromosom[pos1] = individual.chromosom[pos2];
        individual.chromosom[pos2] = temp;
    }
}