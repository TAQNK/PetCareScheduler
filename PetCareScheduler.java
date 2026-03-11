import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.io.*;

public class PetCareScheduler {

    public static Scanner scanner = new Scanner(System.in);
    private static Map<String, Pet> pets = new HashMap<>();


    private static void registerPet() {

        System.out.println("Enter Pet ID:");
        String petId = scanner.nextLine().trim();

        if (pets.containsKey(petId)) {
            System.out.println("Pet ID already exists.");
            return;
        }

        System.out.println("Enter Pet Name:");
        String name = scanner.nextLine();

        System.out.println("Enter Pet Breed:");
        String breed = scanner.nextLine();

        int age;
        int ownerAge;

        while (true) {
            try {
                System.out.println("Enter Pet Age:");
                age = Integer.parseInt(scanner.nextLine());

                System.out.println("Enter Owner Age:");
                ownerAge = Integer.parseInt(scanner.nextLine());

                if (age < 0 || ownerAge < 0)
                    throw new IllegalArgumentException();

                break;

            } catch (NumberFormatException e) {
                System.out.println("Invalid number format.");
            } catch (IllegalArgumentException e) {
                System.out.println("Age cannot be negative.");
            }
        }

        System.out.println("Enter Owner Contact Info:");
        String contactInfo = scanner.nextLine();

        String registrationDate;

        while (true) {
            try {
                System.out.println("Enter Registration Date (yyyy-MM-dd):");
                registrationDate = scanner.nextLine();

                DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                LocalDate.parse(registrationDate, format);

                break;

            } catch (Exception e) {
                System.out.println("Invalid date format.");
            }
        }

        Pet pet = new Pet(petId, name, breed, age, ownerAge, contactInfo, registrationDate);

        pets.put(petId, pet);

        System.out.println("Pet registered successfully!");
    }


    private static void scheduleAppointment() {

        System.out.println("Enter Pet ID:");
        String petId = scanner.nextLine();

        Pet pet = pets.get(petId);

        if (pet == null) {
            System.out.println("Pet not found.");
            return;
        }

        System.out.println("Enter Appointment Type:");
        String appointmentType = scanner.nextLine();

        String appointmentDate;
        String appointmentTime;

        while (true) {
            try {

                System.out.println("Enter Appointment Date (yyyy-MM-dd):");
                appointmentDate = scanner.nextLine();
                LocalDate.parse(appointmentDate);

                System.out.println("Enter Appointment Time (HH:mm:ss):");
                appointmentTime = scanner.nextLine();
                LocalTime.parse(appointmentTime);

                break;

            } catch (Exception e) {
                System.out.println("Invalid date/time format.");
            }
        }

        Appointment appointment = new Appointment(appointmentType, appointmentDate, appointmentTime);

        pet.setAppointments(appointment);

        System.out.println("Appointment scheduled successfully!");
    }


    private static void displayPets(){

        if(pets.isEmpty()){
            System.out.println("No pets registered.");
            return;
        }

        System.out.println("\nDisplay Options:");
        System.out.println("1. All registered pets");
        System.out.println("2. All appointments for a specific pet");
        System.out.println("3. Upcoming appointments for all pets");
        System.out.println("4. Past appointment history for each pet");

        int choice = Integer.parseInt(scanner.nextLine());

        switch(choice){

            case 1:

                System.out.println("\nRegistered Pets:");
                for(Pet p : pets.values()){
                    System.out.println(
                            "ID: " + p.getPetId() +
                            " | Name: " + p.getName() +
                            " | Breed: " + p.getBreed() +
                            " | Age: " + p.getAge() +
                            " | Owner Age: " + p.getOwnerAge() +
                            " | Contact: " + p.getContactInfo()
                    );
                }
                break;


            case 2:

                System.out.println("Enter Pet ID:");
                String petId = scanner.nextLine();

                Pet pet = pets.get(petId);

                if(pet == null){
                    System.out.println("Pet not found.");
                    return;
                }

                if(pet.getAppointments().isEmpty()){
                    System.out.println("No appointments for this pet.");
                    return;
                }

                for(Appointment a : pet.getAppointments()){
                    System.out.println(
                            "Type: " + a.getAppointmentType() +
                            " | Date: " + a.getDate() +
                            " | Time: " + a.getTime()
                    );
                }

                break;


            case 3:

                LocalDate today = LocalDate.now();

                System.out.println("\nUpcoming Appointments:");

                for(Pet p : pets.values()){
                    for(Appointment a : p.getAppointments()){

                        if(a.getDate().isAfter(today) || a.getDate().isEqual(today)){
                            System.out.println(
                                    "Pet: " + p.getName() +
                                    " | Type: " + a.getAppointmentType() +
                                    " | Date: " + a.getDate() +
                                    " | Time: " + a.getTime()
                            );
                        }
                    }
                }

                break;


            case 4:

                LocalDate currentDate = LocalDate.now();

                System.out.println("\nPast Appointment History:");

                for(Pet p : pets.values()){
                    for(Appointment a : p.getAppointments()){

                        if(a.getDate().isBefore(currentDate)){
                            System.out.println(
                                    "Pet: " + p.getName() +
                                    " | Type: " + a.getAppointmentType() +
                                    " | Date: " + a.getDate() +
                                    " | Time: " + a.getTime()
                            );
                        }
                    }
                }

                break;


            default:
                System.out.println("Invalid option.");
        }
}

    private static void generateReport() {

        if (pets.isEmpty()) {
            System.out.println("No pets registered.");
            return;
        }

        LocalDate today = LocalDate.now();
        LocalDate nextWeek = today.plusDays(7);
        LocalDate sixMonthsAgo = today.minusMonths(6);

        System.out.println("\nPets with appointments in next 7 days:");

        for (Pet pet : pets.values()) {

            for (Appointment a : pet.getAppointments()) {

                LocalDate date = a.getDate();

                if ((date.isEqual(today) || date.isAfter(today)) && date.isBefore(nextWeek)) {

                    System.out.println(pet.getName() + " -> "
                            + a.getAppointmentType()
                            + " on " + a.getDate()
                            + " at " + a.getTime());
                }
            }
        }

        System.out.println("\nPets overdue for vet visit (6 months):");

        for (Pet pet : pets.values()) {

            boolean recentVetVisit = false;

            for (Appointment a : pet.getAppointments()) {

                if (a.getAppointmentType().equalsIgnoreCase("vet")) {

                    if (a.getDate().isAfter(sixMonthsAgo)) {
                        recentVetVisit = true;
                        break;
                    }
                }
            }

            if (!recentVetVisit) {
                System.out.println(pet.getName() + " | Owner Contact: " + pet.getContactInfo());
            }
        }
    }


    private static void storeData() {

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("petsData.ser"))) {

            oos.writeObject(pets);
            System.out.println("Data saved successfully.");

        } catch (IOException e) {

            System.out.println("Error saving data.");
        }
    }


    @SuppressWarnings("unchecked")
    private static void loadData() {

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("petsData.ser"))) {

            pets = (Map<String, Pet>) ois.readObject();
            System.out.println("Previous data loaded.");

        } catch (Exception e) {

            System.out.println("No previous data found.");
        }
    }


    public static void main(String[] args) {

        loadData();

        while (true) {

            System.out.println("\n=== PetCareScheduler ===");
            System.out.println("1. Register Pet");
            System.out.println("2. Schedule Appointment");
            System.out.println("3. Store Data");
            System.out.println("4. Display Pets");
            System.out.println("5. Generate Report");
            System.out.println("6. Save and Exit");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:
                    registerPet();
                    break;

                case 2:
                    scheduleAppointment();
                    break;

                case 3:
                    storeData();
                    break;

                case 4:
                    displayPets();
                    break;

                case 5:
                    generateReport();
                    break;

                case 6:
                    storeData();
                    System.out.println("Exiting program...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}