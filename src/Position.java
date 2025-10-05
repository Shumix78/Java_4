enum Position {
    MANAGER("Керівник", 0.15),
    DEVELOPER("Розробник", 0.10),
    TESTER("Тестувальник", 0.05),
    INTERN("Стажист", 0.00);

    private String title;
    private double bonusRate;

    Position(String title, double bonusRate) {
        this.title = title;
        this.bonusRate = bonusRate;
    }

    public String getTitle() {
        return title;
    }
    public double getBonusRate() {
        return bonusRate;
    }
}