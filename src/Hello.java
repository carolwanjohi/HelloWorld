public class Hello {

    public static void main(String[] args) {
        System.out.println("Hello, Carol");

        boolean isAlien = false;
        if (!isAlien) {
            System.out.println("It is not an alien!");
            System.out.println("And I'm scared of aliens");
        }

        int topScore = 80;
        if (topScore < 100) {
            System.out.println("You got the high score!");
        }

        int secondTopScore = 95;
        if ((topScore > secondTopScore) && (topScore < 1000)) {
            System.out.println("Greater than second top score and less than 100");
        }

        if ((topScore > 90) || (secondTopScore <= 90)) {
            System.out.println("Either or both of the conditions are true");
        }

        int newValue = 50;
        if (newValue == 50) { // newValue = 50 -> is using assignment operator
            System.out.println("This is an error");
        }

        boolean isCar = false;
        if (!isCar) { // isCar = true ->  is using assignment operator
            System.out.println("This is not supposed to happen");
        }

        String makeOfCar = "Volkswagen";
        boolean isDomestic = makeOfCar == "Volkswagen" ? false : true;

        if (isDomestic) {
            System.out.println("This car is domestic to our country");
        }

        String s = (isDomestic) ? "This car is domestic" : "This car is not domestic";

        System.out.println(s);

        double firstValue = 20.00D;
        double secondValue = 80.00D;
        double valuesTotal = (firstValue + secondValue) * 100.00D;
        System.out.println("Values total = " + valuesTotal);
        double reminder = valuesTotal % 40.00D;
        System.out.println("Reminder = " + reminder);
        boolean isDivisible = reminder == 0.00D;
        System.out.println("isDivisible = " + isDivisible);
        if (!isDivisible) {
            System.out.println("Got some reminder");
        }
    }
}
