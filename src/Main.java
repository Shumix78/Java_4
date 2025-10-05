import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("------- 7: динамічна диспетчеризація та створення екземплярів ");

        AbstractWorker worker1 = new Employee("Іван Коваленко", 70000, Position.DEVELOPER, 1995);
        IWorker worker2 = new Employee("Олена Мороз", 95000, Position.MANAGER, 1980);
        Employee worker3 = new Employee("Петро Семенюк", 40000, Position.TESTER, 1960); // 1960 - невірний рік
        Employee worker4 = new Employee("Іван Коваленко", 70000, Position.DEVELOPER, 1995);

        System.out.println("\n------Завдання 5, 6: Анонімний клас та статичний метод");
        AbstractWorker anonymousWorker = new AbstractWorker("Анонімний помічник", 15000.0) {
            @Override
            public int calculateAge(int birthYear) {
                return 40;
            }
            //метод анонімного класу для виклику лічильника
            public void displayCount() {
                System.out.println("-> Загальна кількість створених об'єктів (AbstractWorker/Employee): " + AbstractWorker.getInstanceCount());
                this.printBaseInfo();
            }
        };

    //виклик анонімного класу
        System.out.println("-> Кількість об'єктів (викликано зі статичного методу): " + AbstractWorker.getInstanceCount());
        interface IAnonAction {
            void displayCount();
        }

        System.out.println("\n------8: Виведення інформації (toString())");
        System.out.println("1. " + worker1);
        System.out.println("2. " + worker2);
        System.out.println("3. " + worker3);
        System.out.println("4. " + worker4);

        System.out.println("\n------- 9: порівняння об'єктів (equals())");
        boolean eq1_4 = worker1.equals(worker4);
        System.out.println("Порівняння worker1 та worker4 (Іван == Іван): " + eq1_4);
        boolean eq2_3 = worker2.equals(worker3); // Очікується: false (різні люди)
        System.out.println("Порівняння worker2 та worker3 (Олена == Петро): " + eq2_3);

        System.out.println("\n------- 10: enum отримання списку елементів");
        System.out.println("Список всіх можливих посад (Enum): " + Arrays.toString(Position.values()));
        System.out.println("Титул посади 'MANAGER': " + Position.MANAGER.getTitle());

        System.out.println("\n---------12: порівняння об'єктів (compareTo()) та сортування");
        Employee[] employees = { (Employee) worker1, (Employee) worker2, worker3 };

        Arrays.sort(employees);
        System.out.println("Працівники після сортування (за річною зарплатою):");
        for (Employee e : employees) {
            System.out.printf(" - %s (Річна зарплата: %.2f)\n", e.getName(), e.calculateAnnualSalary());
        }

        System.out.println("\n------11:клонування об'єктів");
        Employee original = worker3;
        Employee cloned = original.clone();

        System.out.println("Оригінал: " + original);
        System.out.println("Клон:     " + cloned);
        System.out.println("Оригінал == Клон (посилання): " + (original == cloned));
        System.out.println("Оригінал.equals(Клон) (вміст): " + original.equals(cloned));
    }
}