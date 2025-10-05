abstract class AbstractWorker {
    private static int instanceCount = 0;

    protected final int id;
    protected String name;
    protected double monthlySalary;

    public AbstractWorker(String name, double monthlySalary) {
        // Збільшуємо лічильник та присвоюємо його як ID
        this.id = ++instanceCount;
        this.name = name;
        this.monthlySalary = monthlySalary;
    }

    public abstract int calculateAge(int birthYear);

    public final static int getInstanceCount() {
        return instanceCount;
    }

    public void printBaseInfo() {
        System.out.printf("[BaseInfo] ID: %d, Ім'я: %s, Зарплата: %.2f\n",
                this.id, this.name, this.monthlySalary);
    }

    public String getName() {
        return name;
    }
}