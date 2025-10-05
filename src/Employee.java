import java.util.Objects;
import java.time.Year;

class Employee extends AbstractWorker implements IWorker, Cloneable, Comparable<Employee>{

    private Position positionType;
    private int birthYear;

    // Валідація року народження (адаптовано з вашого коду)
    private void setBirthYearValidated(int year) {
        int MIN_YEAR = 1970;
        int MAX_YEAR = 2007;

        if (year >= MIN_YEAR && year <= MAX_YEAR) {
            this.birthYear = year;
        } else {
            System.err.println("Error: Рік народження " + year + " невірний. Встановлено 0");
            this.birthYear = 0;
        }
    }

    public Employee(){
        super("Невідомо", 0);
        this.positionType = Position.INTERN;
        this.birthYear = 2000;
    }

    public Employee(String name, double monthlySalary, Position positionType, int birthYear) {
        super(name, monthlySalary);
        this.positionType = positionType;
        setBirthYearValidated(birthYear);
    }

    @Override
    public int calculateAge(int birthYear){
        return Year.now().getValue() - birthYear;
    }

    @Override
    public double calculateAnnualSalary(){
        return monthlySalary * 12 * (1 + positionType.getBonusRate());
    }

//перевизначення стандартного методу
    @Override
    public String toString(){
        return String.format("Працівник {ID=%d, Ім'я='%s', Посада=%s, Зарплата_Міс=%.2f, Зарплата_Рік=%.2f, Вік=%d, MIN_WORK_HOURS=%d}",
                id, name, positionType.getTitle(), monthlySalary,
                calculateAnnualSalary(), calculateAge(birthYear), IWorker.MIN_WORK_HOURS);
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return id == employee.id &&
                birthYear == employee.birthYear &&
                Objects.equals(name, employee.name) &&
                positionType == employee.positionType;
    }

    @Override
    public int hashCode(){
        return Objects.hash(id, name, positionType, birthYear);
    }

    @Override
    public Employee clone(){
        try{
            return (Employee) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new InternalError("Клонування не підтримується", e);
        }
    }

    @Override
    public int compareTo(Employee other) {
        //порівн за річною зарплатою
        int salaryComparison = Double.compare(other.calculateAnnualSalary(), this.calculateAnnualSalary());
        if (salaryComparison !=0){
            return salaryComparison;
        }
        return this.name.compareTo(other.name);
    }
}