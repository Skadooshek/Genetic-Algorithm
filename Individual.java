import java.util.Arrays;

public class Individual {
    public boolean[] chromosom;  
    public double fitness;
    public int sumSubset1;  
    public int sumSubset2;  
    
    public Individual() {
        this.chromosom = new boolean[0];  
        this.fitness = 0.0;
        this.sumSubset1 = 0;
        this.sumSubset2 = 0;
    }
    
    public Individual(int size) {
        this.chromosom = new boolean[size];  
        this.fitness = 0.0;
        this.sumSubset1 = 0;
        this.sumSubset2 = 0;
    }
    
    public Individual(boolean[] chromosom) {
        this.chromosom = Arrays.copyOf(chromosom, chromosom.length);
        this.fitness = 0.0;
        this.sumSubset1 = 0;
        this.sumSubset2 = 0;
    }
    
    public Individual copy() {
        Individual copy = new Individual(this.chromosom);
        copy.fitness = this.fitness;
        copy.sumSubset1 = this.sumSubset1;
        copy.sumSubset2 = this.sumSubset2;
        return copy;
    }
    
    public int getLength() {
        return chromosom.length;
    }
}