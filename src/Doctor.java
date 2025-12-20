public class Doctor {

    private int id;
    private String name;
    private String specialization;
    private String availableDays;
    private String availableTime;

    public Doctor(int id, String name, String specialization,
            String availableDays, String availableTime) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.availableDays = availableDays;
        this.availableTime = availableTime;
    }

    public int getId() {
        return id;
    }

    public String getAvailableDays() {
        return availableDays;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + specialization + "," +
                availableDays + "," + availableTime;
    }
}
