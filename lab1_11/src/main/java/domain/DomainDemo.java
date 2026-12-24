// Пакет domain объединяет объекты предметной области и пример их использования.
package domain;

/** Проверка создания объектов предметной области. */
// final запрещает наследование от демонстрационного класса.
public final class DomainDemo {
    // Закрытый конструктор не даёт создать экземпляр извне.
    private DomainDemo() { }

    // JVM запускает статический main без создания объекта DomainDemo.
    public static void main(String[] args) {
        // Суффикс L задаёт long, Java упакует его в Long для конструктора Role.
        Role developer = new Role(1L, "Разработчик");
        // Первый аргумент задаёт код сотрудника, далее идут личные данные.
        Person employee = new Person(1L, "Умахан", "Хасаев", "+7 900 000-00-00",
                // Передаём код и ссылку на одну должность, чтобы они совпадали.
                "umahan@example.com", developer.getId(), developer);
        // println вызывает Role.toString() для вывода должности.
        System.out.println(developer);
        // Person.toString() покажет в том числе название должности.
        System.out.println(employee);
    }
}
