
public class ExactChangeBreakdown {

    public static void main(String[] args) {

        int paid = 2000;
        int fare = 637;

        int change = paid - fare;

        System.out.println("Change Owed: Rs " + change);

        int count500 = change / 500;
        change = change % 500;

        int count200 = change / 200;
        change = change % 200;

        int count100 = change / 100;
        change = change % 100;

        int count50 = change / 50;
        change = change % 50;

        int count20 = change / 20;
        change = change % 20;

        int count10 = change / 10;
        change = change % 10;

        int count5 = change / 5;
        change = change % 5;

        int count2 = change / 2;
        change = change % 2;

        int count1 = change / 1;
        change = change % 1;

        System.out.println("500 x " + count500);
        System.out.println("200 x " + count200);
        System.out.println("100 x " + count100);
        System.out.println("50 x " + count50);
        System.out.println("20 x " + count20);
        System.out.println("10 x " + count10);
        System.out.println("5 x " + count5);
        System.out.println("2 x " + count2);
        System.out.println("1 x " + count1);
    }
}
