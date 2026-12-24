// Модель хранит данные независимо от HTTP и SQL.
package domain;

/** Должность сотрудника. */
// Одну должность могут занимать несколько сотрудников.
public class Role {
    // До вставки идентификатор может быть null.
    private Long id;
    // Название соответствует столбцу rolename.
    private String namerole;

    // Позволяет заполнить поля позднее.
    public Role() { }
    // Новая должность пока без ключа.
    public Role(String namerole) { this.namerole = namerole; }
    // Из базы получаем и ключ, и название.
    public Role(Long id, String namerole) { this.id = id; this.namerole = namerole; }

    // Возвращаем первичный ключ для ссылок и запросов.
    public Long getId() { return id; }
    // Присваиваем объекту код.
    public void setId(Long id) { this.id = id; }
    // JSP читает свойство namerole через геттер.
    public String getNamerole() { return namerole; }
    // Изменяем название в памяти до сохранения.
    public void setNamerole(String namerole) { this.namerole = namerole; }

    // Текстовое представление удобно при отладке.
    @Override public String toString() { return "Role{id=" + id + ", namerole='" + namerole + "'}"; }
}
