package domain;

/** Проверка создания объектов предметной области. */
public final class DomainDemo {
    private DomainDemo() { }

    public static void main(String[] args) {
        Role developer = new Role(1L, "Разработчик");
        Person employee = new Person(1L, "Умахан", "Хасаев", "+7 900 000-00-00",
                "umahan@example.com", developer.getId(), developer);
        System.out.println(developer);
        System.out.println(employee);
    }
}
