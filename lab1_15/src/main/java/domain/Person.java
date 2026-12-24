// Модель хранит данные независимо от HTTP и SQL.
package domain;

/** Сотрудник и его связь с должностью. */
// Экземпляр представляет одного сотрудника.
public class Person {
    // До вставки идентификатор может быть null.
    private Long id;
    // Код должности соответствует внешнему ключу roleid.
    private Long idRole;
    // Имя хранится отдельно от фамилии.
    private String firstName;
    // Фамилия для списка и формы.
    private String lastName;
    // Строка сохраняет плюс и пробелы номера.
    private String phone;
    // Адрес электронной почты.
    private String email;
    // Ссылка позволяет получить название без дополнительного SQL в JSP.
    private Role role;

    // Пустой объект можно заполнить через сеттеры.
    public Person() { }
    // Для вставки код сотрудника ещё не нужен.
    public Person(String firstName, String lastName, String phone, String email, Long idRole) {
        // this отличает поля экземпляра от одноимённых параметров.
        this.firstName = firstName; this.lastName = lastName; this.phone = phone; this.email = email; this.idRole = idRole;
    }
    // Для чтения и обновления нужен уже известный код.
    public Person(Long id, String firstName, String lastName, String phone, String email, Long idRole) {
        // Вызываем первый конструктор и отдельно сохраняем id.
        this(firstName, lastName, phone, email, idRole); this.id = id;
    }
    // Возвращаем первичный ключ для ссылок и запросов.
    public Long getId() { return id; }
    // Присваиваем объекту код.
    public void setId(Long id) { this.id = id; }
    // Возвращаем внешний ключ для записи в базу.
    public Long getIdRole() { return idRole; }
    // Меняем код без автоматической загрузки Role.
    public void setIdRole(Long idRole) { this.idRole = idRole; }
    // JSP читает свойство firstName через этот метод.
    public String getFirstName() { return firstName; }
    // Обновляем имя в памяти.
    public void setFirstName(String firstName) { this.firstName = firstName; }
    // Геттер фамилии для таблицы.
    public String getLastName() { return lastName; }
    // Присваиваем новую фамилию.
    public void setLastName(String lastName) { this.lastName = lastName; }
    // Возвращаем телефон с форматированием.
    public String getPhone() { return phone; }
    // Сохраняем номер строкой.
    public void setPhone(String phone) { this.phone = phone; }
    // Читаем почту для формы.
    public String getEmail() { return email; }
    // Обновляем адрес в объекте.
    public void setEmail(String email) { this.email = email; }
    // Получаем связанную должность.
    public Role getRole() { return role; }
    // Контроллер добавляет найденный объект, сохраняя исходный idRole.
    public void setRole(Role role) { this.role = role; }
    // Свойство roleName вычисляется при чтении и безопасно обрабатывает null.
    public String getRoleName() { return role == null ? "Не назначена" : role.getNamerole(); }
}
