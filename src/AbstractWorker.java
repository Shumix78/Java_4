abstract class AbstractWorker {

    private static int count = 0;
    protected final int id;
    protected String name;
    protected double monthlySalary;
    protected int birthYear;

    public AbstractWorker(String name, double monthlySalary, int birthYear) {
        this.id = ++count;
        this.name = name;
        this.monthlySalary = monthlySalary;
        this.birthYear = birthYear;
    }

    public abstract int calculateAge(int birthYear);

    public void printBaseInfo() {
        System.out.printf("BaseInfo: ID=%d, Ім'я=%s, Зарплата_Міс=%.2f, Рік_нар=%d\n",
                this.id, this.name, this.monthlySalary, this.birthYear);
    }

    public static int getCount() {
        return count;
    }

    public String getName() {
        return name;
    }
}