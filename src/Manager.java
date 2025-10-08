import java.time.Year;
class Manager extends AbstractWorker implements IWorker {
    private final double bonus = 5000;

    public Manager(String name, double monthlySalary, int birthYear) {
        super(name, monthlySalary, birthYear);
    }

    @Override
    public int calculateAge(int birthYear) {
        return Year.now().getValue() - birthYear;
    }

    @Override
    public double calculateAnnualSalary() {
        return (this.monthlySalary * 12) + bonus;
    }

    @Override
    public String toString() {
        return String.format("Менеджер {ID=%d, Ім'я='%s', Зп=%.2f, Бонус в рік=%.2f, вік=%d}",
                id, name, monthlySalary, bonus, calculateAge(birthYear));
    }
}