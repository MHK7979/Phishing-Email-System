public class SimulationExercise {

    private int simulationId;
    private String difficultyLevel;

    public SimulationExercise(int simulationId, String difficultyLevel) {
        this.simulationId = simulationId;
        this.difficultyLevel = difficultyLevel;
    }

    public void startSimulation() {
        System.out.println("Simulation started. Difficulty Level: " + difficultyLevel);
    }

    public void evaluateResponse() {
        System.out.println("Simulation response evaluated successfully.");
    }
}