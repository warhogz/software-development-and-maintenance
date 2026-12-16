package domain;

/** Сотрудник и его связь с должностью. */
public class Person {
    private Long id;
    private Long idRole;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private Role role;

    public Person() { }
    public Person(String firstName, String lastName, String phone, String email, Long idRole) {
        this.firstName = firstName; this.lastName = lastName; this.phone = phone; this.email = email; this.idRole = idRole;
    }
    public Person(Long id, String firstName, String lastName, String phone, String email, Long idRole) {
        this(firstName, lastName, phone, email, idRole); this.id = id;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getIdRole() { return idRole; }
    public void setIdRole(Long idRole) { this.idRole = idRole; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    public String getRoleName() { return role == null ? "Не назначена" : role.getNamerole(); }
}
