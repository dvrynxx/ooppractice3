public class Processor {
    private String model;
    private int cores;

    public Processor(String model, int cores) {
        this.model = model;
        this.cores = cores;
    }

    public void start() {
        System.out.println("Processor " + model + " started, cores: " + cores);
    }
}
