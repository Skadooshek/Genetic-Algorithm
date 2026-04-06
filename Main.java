import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class Main extends JFrame {

    private long seed = 5L;
    private String selectedCrossover = "Jednopunktowe";
    private String selectedMutation = "Flip bitu";
    private String selectedSelection = "Turniej";

    private JTextField initFitnessField;
    private JTextField finalFitnessField;
    private JTextField bestChromosomeField;
    private JTextField generationsField;
    private JTextField initialBestFitnessField;
    private JTextField finalBestFitnessField;

    private JSlider seedSlider;
    private JLabel seedValueLabel;

    private JSlider crossoverProbSlider;
    private JLabel crossoverProbLabel;

    private JSlider mutationProbSlider;
    private JLabel mutationProbLabel;

    private JSpinner popSizeSpinner;
    private JSpinner generationsSpinner;
    private JSpinner numbersSpinner;

    private JPanel crossoverPanel;
    private JPanel mutationPanel;
    private JPanel selectionPanel;

    private JButton runButton;

    public Main() {
        setTitle("Konfigurator Algorytmu Genetycznego");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 800);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        JPanel categoriesPanel = new JPanel(new GridLayout(3, 1, 15, 15));
        categoriesPanel.setBorder(BorderFactory.createTitledBorder("Kategorie operatorów"));

        crossoverPanel = createCategoryPanel("Krzyżowanie",
                new String[]{"Jednopunktowe", "Dwupunktowe", "Jednorodne"},
                "Jednopunktowe",
                v -> selectedCrossover = v);

        mutationPanel = createCategoryPanel("Mutacja",
                new String[]{"Flip bitu", "Reset losowy", "Zamiana genów"},
                "Flip bitu",
                v -> selectedMutation = v);

        selectionPanel = createCategoryPanel("Selekcja",
                new String[]{"Ruletka", "Turniej", "Rankingowa"},
                "Turniej",
                v -> selectedSelection = v);

        categoriesPanel.add(crossoverPanel);
        categoriesPanel.add(mutationPanel);
        categoriesPanel.add(selectionPanel);

        add(categoriesPanel, BorderLayout.NORTH);

        JPanel paramsPanel = new JPanel(new GridLayout(4, 2, 15, 15));

        seedSlider = new JSlider(1, 10, 5);
        seedSlider.setOrientation(JSlider.VERTICAL);
        seedValueLabel = new JLabel("5", JLabel.CENTER);
        seedSlider.addChangeListener(e -> {
            seed = seedSlider.getValue();
            seedValueLabel.setText(String.valueOf(seed));
        });

        paramsPanel.add(createParameterPanel("Seed:", p -> {
            p.add(seedSlider);
            p.add(seedValueLabel);
        }));
        
        crossoverProbSlider = new JSlider(0, 100, 80);
        crossoverProbSlider.setOrientation(JSlider.VERTICAL);
        crossoverProbLabel = new JLabel("80%", JLabel.CENTER);
        crossoverProbSlider.addChangeListener(e -> 
            crossoverProbLabel.setText(crossoverProbSlider.getValue() + "%")
        );

        paramsPanel.add(createParameterPanel("Krzyżowanie:", p -> {
            p.add(crossoverProbSlider);
            p.add(crossoverProbLabel);
        }));

        mutationProbSlider = new JSlider(0, 100, 5);
        mutationProbSlider.setOrientation(JSlider.VERTICAL);
        mutationProbLabel = new JLabel("5%", JLabel.CENTER);
        mutationProbSlider.addChangeListener(e -> 
            mutationProbLabel.setText(mutationProbSlider.getValue() + "%")
        );

        paramsPanel.add(createParameterPanel("Mutacja:", p -> {
            p.add(mutationProbSlider);
            p.add(mutationProbLabel);
        }));

        popSizeSpinner = new JSpinner(new SpinnerNumberModel(50, 10, 500, 10));
        paramsPanel.add(createParameterPanel("Populacja:", p -> p.add(popSizeSpinner)));

        generationsSpinner = new JSpinner(new SpinnerNumberModel(100, 10, 1000, 10));
        paramsPanel.add(createParameterPanel("Pokolenia:", p -> p.add(generationsSpinner)));

        numbersSpinner = new JSpinner(new SpinnerNumberModel(150, 10, 1000, 10));
        paramsPanel.add(createParameterPanel("Number of numbers:", p -> p.add(numbersSpinner)));

        add(paramsPanel, BorderLayout.CENTER);

        JPanel resultsPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        resultsPanel.setBorder(BorderFactory.createTitledBorder("Wyniki"));

        initFitnessField = createResultField("---");
        finalFitnessField = createResultField("---");
        initialBestFitnessField = createResultField("---");
        finalBestFitnessField = createResultField("---");
        generationsField = createResultField("---");
        bestChromosomeField = createResultField("---");

        resultsPanel.add(new JLabel("Średni fitness start:"));
        resultsPanel.add(initFitnessField);
        resultsPanel.add(new JLabel("Średni fitness koniec:"));
        resultsPanel.add(finalFitnessField);
        resultsPanel.add(new JLabel("Najlepszy fitness start:"));
        resultsPanel.add(initialBestFitnessField);
        resultsPanel.add(new JLabel("Najlepszy fitness koniec:"));
        resultsPanel.add(finalBestFitnessField);
        resultsPanel.add(new JLabel("Pokolenia:"));
        resultsPanel.add(generationsField);
        resultsPanel.add(new JLabel("Najlepszy chromosom:"));
        resultsPanel.add(bestChromosomeField);

        runButton = new JButton("▶ Uruchom algorytm");
        runButton.setPreferredSize(new Dimension(300, 50));
        runButton.setBackground(new Color(34, 139, 34));
        runButton.setForeground(Color.WHITE);

        runButton.addActionListener(e -> runGeneticAlgorithm());

        JPanel buttonPanel = new JPanel(new BorderLayout());
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rightPanel.add(runButton);
        rightPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 10));

        buttonPanel.add(rightPanel, BorderLayout.SOUTH);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(resultsPanel, BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JPanel createParameterPanel(String text, Consumer<JPanel> c) {
        JPanel p = new JPanel(new BorderLayout(0, 5));
        p.add(new JLabel(text, JLabel.CENTER), BorderLayout.NORTH);
        JPanel center = new JPanel(new FlowLayout(FlowLayout.CENTER));
        c.accept(center);
        p.add(center, BorderLayout.CENTER);
        return p;
    }

    private JPanel createCategoryPanel(String title, String[] opts, String def, Consumer<String> onSelect) {
        JPanel p = new JPanel();
        p.setBorder(BorderFactory.createTitledBorder(title));
        ButtonGroup g = new ButtonGroup();

        for (String o : opts) {
            JToggleButton b = new JToggleButton(o);
            g.add(b);
            p.add(b);
            if (o.equals(def)) b.setSelected(true);

            b.addActionListener(e -> onSelect.accept(o));
        }
        return p;
    }

    private JTextField createResultField(String t) {
        JTextField f = new JTextField(t, 15);
        f.setEditable(false);
        return f;
    }
    
    private String chromosomeToString(boolean[] chromosome) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < Math.min(50, chromosome.length); i++) {
            sb.append(chromosome[i] ? '1' : '0');
        }
        if (chromosome.length > 50) {
            sb.append("...");
        }
        return sb.toString();
    }
    
    private void runGeneticAlgorithm() {
        int populationSize = (int) popSizeSpinner.getValue();
        int maxGenerations = (int) generationsSpinner.getValue();
        int numbersQuantity = (int) numbersSpinner.getValue();
        double crossoverProb = crossoverProbSlider.getValue() / 100.0;
        double mutationProb = mutationProbSlider.getValue() / 100.0;
        
        Mutation.setSeed(seed);
        Crossover.setSeed(seed);

        Initialization.setup(populationSize, numbersQuantity, seed);
        Initialization.randomized();
        FitnessEvaluation.loadNumbers();
        
        Individual[] population = Initialization.population_generation();
        FitnessEvaluation.evaluatePopulation(population);
        
        double initialAvgFitness = FitnessEvaluation.getAverageFitness(population);
        double initialBestFitness = FitnessEvaluation.getBestFitness(population);
        initFitnessField.setText(String.format("%.2f", initialAvgFitness));
        initialBestFitnessField.setText(String.format("%.2f", initialBestFitness));
        
        for (int generation = 0; generation < maxGenerations; generation++) {
            Individual[] newPopulation = new Individual[populationSize];
            
            Individual bestIndividual = FitnessEvaluation.getBestIndividual(population);
            newPopulation[0] = bestIndividual.copy();
            
            for (int i = 1; i < populationSize; i += 2) {
                Individual[] parents = Selection.selectParents(population, selectedSelection, 3);
                
                Individual[] offspring = Crossover.crossover(parents[0], parents[1], 
                                        selectedCrossover, crossoverProb);
                
                Mutation.mutate(offspring[0], selectedMutation, mutationProb);
                Mutation.mutate(offspring[1], selectedMutation, mutationProb);
                
                FitnessEvaluation.evaluateFitness(offspring[0]);
                FitnessEvaluation.evaluateFitness(offspring[1]);
                
                newPopulation[i] = offspring[0];
                if (i + 1 < populationSize) {
                    newPopulation[i + 1] = offspring[1];
                }
            }
            
            population = SurvivorSelection.selectSurvivors(population, newPopulation, populationSize);
            
            if (generation % 10 == 0) {
                double avgFitness = FitnessEvaluation.getAverageFitness(population);
                double bestFitness = FitnessEvaluation.getBestFitness(population);
                System.out.printf("Pokolenie %d: Średni fitness=%.2f, Najlepszy fitness=%.2f%n", 
                                generation, avgFitness, bestFitness);
            }
        }
        
        double finalAvgFitness = FitnessEvaluation.getAverageFitness(population);
        double finalBestFitness = FitnessEvaluation.getBestFitness(population);
        Individual finalBest = FitnessEvaluation.getBestIndividual(population);
        
        finalFitnessField.setText(String.format("%.2f", finalAvgFitness));
        finalBestFitnessField.setText(String.format("%.2f", finalBestFitness));
        generationsField.setText(String.valueOf(maxGenerations));
        bestChromosomeField.setText(chromosomeToString(finalBest.chromosom));
        
        System.out.println("\n=== WYNIKI KOŃCOWE ===");
        System.out.println("Typ mutacji: " + selectedMutation);
        System.out.println("Typ krzyżowania: " + selectedCrossover);
        System.out.println("Typ selekcji: " + selectedSelection);
        System.out.println("Prawdopodobieństwo krzyżowania: " + (crossoverProb * 100) + "%");
        System.out.println("Prawdopodobieństwo mutacji: " + (mutationProb * 100) + "%");
        System.out.println("Najlepszy fitness: " + finalBestFitness);
    }

    public static void main(String[] args) {
        System.setProperty("sun.java2d.uiScale", "1.0");
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");

        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}