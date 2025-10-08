import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args)  throws CloneNotSupportedException{
        System.out.println("7:декілька екземплярів класу:");
        Employee worker1 = new Employee("Олена Мороз", 95000.0, Position.HR, 1980);
        Employee worker2 = new Employee("Петро Семенюк", 40000.0, Position.TESTER, 1960);
        Employee worker3 = new Employee("Іван Коваленко", 70000.0, Position.DEVELOPER, 1995);
        Manager manager1 = new Manager("Світлана Петренко", 120000.0, 1985);

        List<Employee> employees = new ArrayList<>(Arrays.asList(worker1, worker2, worker3));
        for (Employee worker : employees) {
            worker.printBaseInfo();
        }
        System.out.println("5, 6: Анонімний клас та статичний метод");
        AbstractWorker anonymousWorker = new AbstractWorker("анонім", 1000.0, 2000) {
            @Override
            public int calculateAge(int birthYear) {
                return 0;
            }
        };

        System.out.println("\n8, 9: Виведення інформації (toString) та Manager");
        System.out.println("1. "+ worker1);
        System.out.println("2. " +worker2);
        System.out.println("3. "+ worker3);
        System.out.println("4. " + manager1);

        System.out.println("\n10: Сортування (Comparable)");
        Collections.sort(employees); //сорт по зменшенню зп

        System.out.println("Працівники після сортування (за річною зарплатою):");
        for (Employee e : employees) {
            System.out.printf("- %s (Річна зарплата: %.2f)\n", e.getName(), e.calculateAnnualSalary());
        }

        System.out.println("\n11: Клонування об'єктів (Cloneable/equals/hashCode)");
        Employee original = worker3;
        Employee cloned = original.clone();

        System.out.println("Оригінал: " + original);
        System.out.println("Клон: " + cloned);

        System.out.println("Оригінал == Клон (посилання): " + (original == cloned));
        System.out.println("Оригінал.equals(Клон) (вміст): " + original.equals(cloned));
    }
}