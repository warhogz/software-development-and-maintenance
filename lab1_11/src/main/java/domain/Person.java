// Пакет domain объединяет объекты предметной области и пример их использования.
package domain;

/** Класс данных о сотруднике. */
// Один экземпляр Person описывает одного сотрудника.
public class Person {
    // Long допускает null, пока объекту не присвоили идентификатор.
    private Long id;
    // Имя хранится отдельно, чтобы его можно было вывести без фамилии.
    private String firstName;
    // Закрытое поле фамилии доступно снаружи через методы.
    private String lastName;
    // Строка сохраняет плюс, пробелы и начальные нули номера.
    private String phone;
    // Адрес электронной почты хранится как текст.
    private String email;
    // Числовой код связанной должности можно хранить даже без объекта Role.
    private Long idRole;
    // Ссылка на Role даёт доступ к названию должности по объекту.
    private Role role;

    // Пустой конструктор позволяет заполнить свойства позже через сеттеры.
    public Person() { }

    // В этом варианте у нового сотрудника ещё нет собственного id.
    public Person(String firstName, String lastName, String phone, String email, Role role) {
        // this указывает на поля текущего сотрудника, справа стоят параметры.
        this.firstName = firstName; this.lastName = lastName; this.phone = phone; this.email = email;
        // Через сеттер сразу заполняем и ссылку, и код должности.
        setRole(role);
    }

    // Полный конструктор принимает уже известные коды сотрудника и должности.
    public Person(Long id, String firstName, String lastName, String phone, String email, Long idRole, Role role) {
        // Копируем идентификатор и личные данные в текущий объект.
        this.id = id; this.firstName = firstName; this.lastName = lastName; this.phone = phone; this.email = email;
        // Код и ссылка присваиваются независимо, их согласованность проверяет вызывающий код.
        this.idRole = idRole; this.role = role;
    }

    // Возвращаем код текущего объекта.
    public Long getId() { return id; }
    // Записываем переданный код в поле экземпляра.
    public void setId(Long id) { this.id = id; }
    // Читаем имя сотрудника.
    public String getFirstName() { return firstName; }
    // Меняем имя, сохраняя фамилию.
    public void setFirstName(String firstName) { this.firstName = firstName; }
    // Читаем фамилию отдельно от имени.
    public String getLastName() { return lastName; }
    // Обновляем фамилию текущего сотрудника.
    public void setLastName(String lastName) { this.lastName = lastName; }
    // Возвращаем телефон с исходным форматированием.
    public String getPhone() { return phone; }
    // Сохраняем номер как строку.
    public void setPhone(String phone) { this.phone = phone; }
    // Получаем почту для вывода или связи.
    public String getEmail() { return email; }
    // Присваиваем адрес без проверки формата.
    public void setEmail(String email) { this.email = email; }
    // Получаем код должности без обращения к объекту Role.
    public Long getIdRole() { return idRole; }
    // Меняем только код, поле role остаётся прежним.
    public void setIdRole(Long idRole) { this.idRole = idRole; }
    // Возвращаем ссылку на должность, которая может быть null.
    public Role getRole() { return role; }
    // При снятии должности очищаем код, иначе берём его из переданного объекта.
    public void setRole(Role role) { this.role = role; this.idRole = role == null ? null : role.getId(); }
    // Проверка на null позволяет вывести «Не назначена» без вызова метода у null.
    public String getRoleName() { return role == null ? "Не назначена" : role.getNamerole(); }

    // Компилятор проверяет, что метод переопределяет Object.toString().
    @Override
    // Переопределяем Object.toString(), чтобы println выводил данные сотрудника.
    public String toString() {
        // Начинаем строку с кода, имени и фамилии.
        return "Person {id=" + id + ", firstName='" + firstName + "', lastName='" + lastName
                // Добавляем контакты и безопасно получаем название через getRoleName().
                + "', phone='" + phone + "', email='" + email + "', role='" + getRoleName() + "'}";
    }
}
