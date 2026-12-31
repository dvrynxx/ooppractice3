public class Laptop {
    private String brand;
    private final Processor processor;

    public Laptop(String brand, String processorModel, int cores) {
        this.brand = brand;
        this.processor = new Processor(processorModel, cores);
    }

    public void turnOn() {
        System.out.println("Turning on " + brand);
        processor.start();
    }
}
