import java.io.*;
import java.util.*;

public class FitnessEvaluation {
    private static int[] numbers;
    private static int totalSum;
    
    public static void loadNumbers() {
        numbers = new int[0];
        try (Scanner scanner = new Scanner(new File("numbers.txt"))) {
            List<Integer> list = new ArrayList<>();
            while (scanner.hasNextInt()) {
                list.add(scanner.nextInt());
            }
            numbers = list.stream().mapToInt(i -> i).toArray();
            
            totalSum = 0;
            for (int num : numbers) {
                totalSum += num;
            }
            
            System.out.println("Wczytano " + numbers.length + " liczb z pliku");
            System.out.println("Suma wszystkich liczb: " + totalSum);
        } catch (FileNotFoundException e) {
            System.err.println("Nie znaleziono pliku numbers.txt: " + e);
        }
    }
    
    public static void evaluateFitness(Individual individual) {
        if (individual.chromosom.length != numbers.length) {
            individual.fitness = 0;
            return;
        }
        
        int sumSubset1 = 0;
        for (int i = 0; i < individual.chromosom.length; i++) {
            if (individual.chromosom[i]) {
                sumSubset1 += numbers[i];
            }
        }
        
        int sumSubset2 = totalSum - sumSubset1;
        
        int difference = Math.abs(sumSubset1 - sumSubset2);
        
        individual.fitness = -difference; 
        
        individual.sumSubset1 = sumSubset1;
        individual.sumSubset2 = sumSubset2;
    }
    
    public static void evaluatePopulation(Individual[] population) {
        for (Individual individual : population) {
            evaluateFitness(individual);
        }
    }
    
    public static double getBestFitness(Individual[] population) {
        double best = Double.NEGATIVE_INFINITY;
        for (Individual individual : population) {
            if (individual.fitness > best) {
                best = individual.fitness;
            }
        }
        return best;
    }
    
    public static double getAverageFitness(Individual[] population) {
        double sum = 0;
        for (Individual individual : population) {
            sum += individual.fitness;
        }
        return sum / population.length;
    }
    
    public static Individual getBestIndividual(Individual[] population) {
        Individual best = population[0];
        for (Individual individual : population) {
            if (individual.fitness > best.fitness) {
                best = individual;
            }
        }
        return best;
    }
    
    public static void printPartition(Individual individual) {
        System.out.println("Podział zbioru:");
        System.out.print("Podzbiór 1 (bity=1): ");
        for (int i = 0; i < individual.chromosom.length; i++) {
            if (individual.chromosom[i]) {
                System.out.print(numbers[i] + " ");
            }
        }
        System.out.println("\nSuma podzbioru 1: " + individual.sumSubset1);
        
        System.out.print("Podzbiór 2 (bity=0): ");
        for (int i = 0; i < individual.chromosom.length; i++) {
            if (!individual.chromosom[i]) {
                System.out.print(numbers[i] + " ");
            }
        }
        System.out.println("\nSuma podzbioru 2: " + individual.sumSubset2);
        System.out.println("Różnica: " + Math.abs(individual.sumSubset1 - individual.sumSubset2));
    }
}