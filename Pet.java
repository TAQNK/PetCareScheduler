import java.io.Serializable;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Pet implements Serializable {

    private String petId;
    private String name;
    private String breed;
    private int age;
    private int ownerAge;
    private String contactInfo;
    private LocalDate registrationDate;
    private List<Appointment> appointments;

    public Pet(String petId, String name, String breed, int age, int ownerAge, String contactInfo, String registrationDate) {

        this.petId = petId;
        this.name = name;
        this.breed = breed;
        this.age = age;
        this.ownerAge = ownerAge;
        this.contactInfo = contactInfo;

        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        this.registrationDate = LocalDate.parse(registrationDate, format);

        this.appointments = new ArrayList<>();
    }

    public void setPetId(String petId) {
        this.petId = petId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setOwnerAge(int ownerAge) {
        this.ownerAge = ownerAge;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public void setRegistrationDate(String registrationDate) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        this.registrationDate = LocalDate.parse(registrationDate, format);
    }

    public void setAppointments(Appointment appointment) {
        this.appointments.add(appointment);
    }

    public String getPetId() {
        return this.petId;
    }

    public String getName() {
        return this.name;
    }

    public String getBreed() {
        return this.breed;
    }

    public int getAge() {
        return this.age;
    }

    public int getOwnerAge() {
        return this.ownerAge;
    }

    public String getContactInfo() {
        return this.contactInfo;
    }

    public LocalDate getRegistrationDate() {
        return this.registrationDate;
    }

    public List<Appointment> getAppointments() {
        return this.appointments;
    }
}