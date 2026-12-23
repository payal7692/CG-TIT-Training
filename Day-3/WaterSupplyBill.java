
public class WaterSupplyBill {

    public static void main(String[] args) {

        int usage = 65;

        double charge = 0;
        double rebate = 0;
        double levy = 0;
        double finalBill;

        if (usage <= 20) {
            charge = usage * 15;
        }
        else if (usage <= 50) {
            charge = (20 * 15) + ((usage - 20) * 28);
        }
        else {
            charge = (20 * 15) + (30 * 28)
                    + ((usage - 50) * 42);
        }

        if (usage < 15) {
            rebate = 100;
        }
        else if (usage > 60) {
            levy = charge * 12 / 100;
        }

        finalBill = charge - rebate + levy;

        System.out.println("Water Usage: " + usage + " kL");
        System.out.println("Usage Charge: Rs " + charge);
        System.out.println("Rebate: Rs " + rebate);
        System.out.println("Water Stress Levy: Rs " + levy);
        System.out.println("Final Bill: Rs " + finalBill);
    }
}
