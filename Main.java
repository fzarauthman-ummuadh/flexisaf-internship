interface TimeCalculator {
    int getHoursInDay();

    void displayHours();
}

class Day implements TimeCalculator {
    public int getHoursInDay() {
        return 24;
    }

    public void displayHours() {
        System.out.println(" Hi Fatima There are " + getHoursInDay() + " hours in a day.");
    }
}

public class Main {
    public static void main(String[] args) {
        Day day = new Day();
        day.displayHours();
    }
}
