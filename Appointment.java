import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Appointment implements Serializable {

    private String appointmentType;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;

    public Appointment(String appointmentType, String appointmentDate, String appointmentTime) {

        this.appointmentType = appointmentType;

        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        this.appointmentDate = LocalDate.parse(appointmentDate, dateFormat);

        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HH:mm:ss");
        this.appointmentTime = LocalTime.parse(appointmentTime, timeFormat);
    }

    public void setAppointmentType(String appointmentType) {
        this.appointmentType = appointmentType;
    }

    public void setDate(String date) {
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        this.appointmentDate = LocalDate.parse(date, dateFormat);
    }

    public void setTime(String time) {
        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HH:mm:ss");
        this.appointmentTime = LocalTime.parse(time, timeFormat);
    }

    public LocalTime getTime() {
        return this.appointmentTime;
    }

    public LocalDate getDate() {
        return this.appointmentDate;
    }

    public String getAppointmentType() {
        return this.appointmentType;
    }
}