package by.hometask.jdbchometask.entity;

public class PatientEntity {
    private Long id;
    private String name;
    private String surname;
    private String diagnosis;
    private Long ward;
    private Long age;
    public PatientEntity() {}

    public PatientEntity(Long id, String name, String surname, String diagnosis, Long ward, Long age) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.diagnosis = diagnosis;
        this.ward = ward;
        this.age = age;
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return name;
    }

    public void setFirstName(String firstName) {
        this.name = firstName;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public Long getWard() {
        return ward;
    }

    public void setWard(Long ward) {
        this.ward = ward;
    }

    public Long getAge() {
        return age;
    }

    public void setAge(Long age) {
        this.age = age;
    }

    // Переопределение toString() для удобства
    @Override
    public String toString() {
        return "Patient{" +
                "id=" + id +
                ", firstName='" + name + '\'' +
                ", lastName='" + surname + '\'' +
                ", diagnosis='" + diagnosis + '\'' +
                ", ward=" + ward +
                ", age=" + age +
                '}';
    }
}
