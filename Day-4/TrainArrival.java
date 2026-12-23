public class TrainArrival {
    public static void main(String[] args) {

        int hour = 22;
        int minute = 45;
        int duration = 195;

        int totalMinutes = (hour * 60) + minute + duration;

        int daysAhead = totalMinutes / 1440;

        int remainingMinutes = totalMinutes % 1440;

        int arrivalHour = remainingMinutes / 60;

        int arrivalMinute = remainingMinutes % 60;

        System.out.println("Days Ahead: " + daysAhead);
        System.out.println("Arrival Time: " + arrivalHour + ":" + arrivalMinute);
    }
}