class Auto {
    private String name;
    private int year;
    private int totalDistance;
    private static int totalCarsCreated = 0;

    public Auto(String name, int year, int totalDistance) {
        this.name = name;
        this.year = year;
        this.totalDistance = totalDistance;
        totalCarsCreated++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getTotalDistance() {
        return totalDistance;
    }

    public void setTotalDistance(int totalDistance) {
        this.totalDistance = totalDistance;
    }

    public void drive(int distance) {
        this.totalDistance += distance;
    }

    public static int getTotalCarsCreated() {
        return totalCarsCreated;
    }

    @Override
    public String toString() {
        return name + " (" + year + ") " + totalDistance + " km";
    }
}

class ElectricAuto extends Auto {
    private int batteryCapacity;

    public ElectricAuto(String name, int year, int totalDistance, int batteryCapacity) {
        super(name, year, totalDistance);
        this.batteryCapacity = batteryCapacity;
    }

    public int getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(int batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    public void drive(int distance) {
        int batteryConsumption = distance / 5;
        if (batteryCapacity >= batteryConsumption) {
            super.drive(distance);
            batteryCapacity -= batteryConsumption;
        } else {
            System.out.println("Nevar nobraukt " + distance + " km. Nepietiek baterijas!");
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", baterija: " + batteryCapacity + " kWh";
    }
}

public class Main {
    public static void main(String[] args) {
        Auto bmw = new Auto("BMW", 2010, 305000);
        Auto tesla = new Auto("Tesla", 2022, 10000);

        bmw.drive(200);

        System.out.println(bmw);
        System.out.println(tesla);

        ElectricAuto nissan = new ElectricAuto("Nissan Leaf", 2020, 5000, 40);
        System.out.println(nissan);
        nissan.drive(100);
        System.out.println(nissan);

        nissan.drive(200);

        System.out.println("Kopējais izveidoto auto skaits: " + Auto.getTotalCarsCreated());
    }
}