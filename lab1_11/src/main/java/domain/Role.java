// Пакет domain объединяет объекты предметной области и пример их использования.
package domain;

/** Класс данных о должности сотрудника. */
// Одну должность могут разделять несколько сотрудников.
public class Role {
    // Long допускает null, пока объекту не присвоили идентификатор.
    private Long id;
    // Храним название должности, которое увидит пользователь.
    private String namerole;

    // Создаём пустой объект для последующего заполнения.
    public Role() { }
    // Если известно только название, id пока останется null.
    public Role(String namerole) { this.namerole = namerole; }
    // При известных коде и названии заполняем оба поля сразу.
    public Role(Long id, String namerole) { this.id = id; this.namerole = namerole; }

    // Возвращаем код текущего объекта.
    public Long getId() { return id; }
    // Записываем переданный код в поле экземпляра.
    public void setId(Long id) { this.id = id; }
    // Возвращаем название, которое использует Person.getRoleName().
    public String getNamerole() { return namerole; }
    // Меняем название у объекта, на который могут ссылаться сотрудники.
    public void setNamerole(String namerole) { this.namerole = namerole; }

    // Компилятор проверяет, что метод переопределяет Object.toString().
    @Override
    // При печати объекта показываем код и название должности.
    public String toString() { return "Role {id=" + id + ", nameRole='" + namerole + "'}"; }
}
