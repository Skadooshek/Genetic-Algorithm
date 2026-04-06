import java.io.*;
import java.util.*;

public class Initialization {
    private static int numbersQuantity;
    private static int populationSize;
    private static Random random;
    
    public static void setup(int popSize, int numbersQty, long seed) {
        populationSize = popSize;
        numbersQuantity = numbersQty;
        random = new Random();
    }
    
    public static void randomized() {
        try (PrintWriter writer = new PrintWriter("numbers.txt")) {
            for (int i = 0; i < numbersQuantity; i++) {
                int pom = random.nextInt(1000);
                writer.print(pom + " ");
            }
            System.out.println("Zapisano " + numbersQuantity + " liczb do numbers.txt");
        } catch (FileNotFoundException e) {
            System.err.println("Błąd zapisu pliku: " + e);
        }
    }
    
    public static Individual[] population_generation() {
        Individual[] population = new Individual[populationSize];
        
        for (int i = 0; i < populationSize; i++) {
            Individual individual = new Individual(numbersQuantity);
            setBinary(individual);
            population[i] = individual;
        }
        
        System.out.println("Wygenerowano populację: " + populationSize + " osobników");
        return population;
    }
    
    private static void setBinary(Individual individual) {
        for (int i = 0; i < individual.chromosom.length; i++) {
            individual.chromosom[i] = random.nextBoolean();
        }
    }
}