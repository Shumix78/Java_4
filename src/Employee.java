import java.util.Objects;
import java.time.Year;
class Employee extends AbstractWorker implements IWorker, Cloneable, Comparable<Employee> {
    private final Position positionType;

    public Employee(String name, double monthlySalary, Position positionType, int birthYear) {
        super(name, monthlySalary, birthYear);
        this.positionType = positionType;
    }

    @Override
    public int calculateAge(int birthYear) {
        return Year.now().getValue() - birthYear;
    }

    @Override
    public double calculateAnnualSalary() {
        return this.monthlySalary * 12;
    }

    @Override
    public Employee clone() throws CloneNotSupportedException {
            return (Employee) super.clone();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return id == employee.id &&
                Double.compare(employee.monthlySalary, monthlySalary) == 0 &&
                birthYear == employee.birthYear &&
                Objects.equals(name, employee.name) &&
                positionType == employee.positionType;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, monthlySalary, positionType, birthYear);
    }

    @Override
    public int compareTo(Employee other) {
        int salaryComparison = Double.compare(other.calculateAnnualSalary(), this.calculateAnnualSalary());
        if (salaryComparison != 0) {
            return salaryComparison;
        }
        return this.name.compareTo(other.name);
    }

    @Override
    public String toString() {
        return String.format("Працівник {ID=%d, Ім'я='%s', Позиція=%s, Зп=%.2f, вік=%d}",
                id, name, positionType, monthlySalary, calculateAge(birthYear));
    }
}