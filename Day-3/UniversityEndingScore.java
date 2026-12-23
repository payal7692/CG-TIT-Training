public class UniversityEndingScore {

    public static void main(String[] args) {

        int marks1 = 92;
        int marks2 = 88;
        int marks3 = 90;

        int total = marks1 + marks2 + marks3;

        double percentage = (total / 300.0) * 100;

        double score = percentage / 10.0;

        String standing;

        if (marks1 < 40 || marks2 < 40 || marks3 < 40) {
            standing = "Fail";
        }
        else if (score >= 8.5 &&
                 marks1 >= 50 &&
                 marks2 >= 50 &&
                 marks3 >= 50) {
            standing = "First Division with Distinction";
        }
        else if (score >= 6.0) {
            standing = "First Division";
        }
        else if (score >= 4.0) {
            standing = "Pass";
        }
        else {
            standing = "Fail";
        }

        System.out.println("Percentage: " + percentage + "%");
        System.out.println("10-Point Score: " + score);
        System.out.println("Ending Standing: " + standing);
    }
}