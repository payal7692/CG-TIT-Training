
public class SmartThermostat {

    // User-defined method
    public static String selectThermostatMode(char season, double temp) {

        String mode;

        if (season == 'S') {

            if (temp > 28) {
                mode = "High Cool";
            }
            else if (temp >= 23 && temp <= 28) {
                mode = "Eco Cool";
            }
            else {
                mode = "Fan Only";
            }

        }

        else if (season == 'W') {

            if (temp < 16) {
                mode = "High Heat";
            }
            else if (temp >= 16 && temp <= 22) {
                mode = "Eco Heat";
            }
            else {
                mode = "Fan Only";
            }

        }

        else {
            mode = "Invalid Season";
        }

        return mode;
    }

    public static void main(String[] args) {

        char season = 'S';
        double temp = 26;

        // Calling user-defined method
        String result = selectThermostatMode(season, temp);

        String seasonName;

        if (season == 'S') {
            seasonName = "Summer";
        }
        else if (season == 'W') {
            seasonName = "Winter";
        }
        else {
            seasonName = "Invalid";
        }

        // Display output
        System.out.println("Season: " + seasonName
                + " | Temp: " + temp
                + " C -> Mode: " + result);
    }
}
