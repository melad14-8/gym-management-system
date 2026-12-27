package model;

public class GymClass {

    private String className;
    private String trainerName;
    private String time;
    private int capacity;

    public GymClass(String className, String trainerName, String time, int capacity) {
        this.className = className;
        this.trainerName = trainerName;
        this.time = time;
        this.capacity = capacity;
    }

    public String getClassName() {
        return className;
    }

    public String getTrainerName() {
        return trainerName;
    }

    public String getTime() {
        return time;
    }

    public int getCapacity() {
        return capacity;
    }
}