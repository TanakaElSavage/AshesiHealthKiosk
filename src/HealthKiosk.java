import java.util.Scanner;
import java.util.Random;

//Tanaka Petros Dongo
//ID-54452028
// OOP Programming Lab 2

public class HealthKiosk {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);//Scanner initialisation
        Random rand = new Random();

        System.out.println("Welcome to Ashesi Health Kiosk!!!!");

        //TASK 1: Service Router
        System.out.print("Enter service code (P/L/T/C): ");
        char serviceCode = input.next().toUpperCase().charAt(0);

        String service = "";//service variable initialization
        switch (serviceCode) {
            case 'P': service = "PHARMACY"; System.out.println("Go to: Pharmacy Desk");
            break;
            case 'L': service = "LAB"; System.out.println("Go to: Lab Desk");
            break;
            case 'T': service = "TRIAGE"; System.out.println("Go to: Triage Desk");
            break;
            case 'C': service = "COUNSELING"; System.out.println("Go to: Counseling Desk");
            break;
            default:  System.out.println("Invalid service code");
                return; // exit if input is invalid
        }

        //TASK 2: Mini Health Metric
        double metricValue = 0;
        double bmiValue = 0;
        if (service.equals("TRIAGE")) {
            System.out.println("Choose health metric: 1 = BMI, 2 = Dosage, 3 = Trig");
            int choice = input.nextInt();

            if (choice == 1) {
                System.out.print("Enter weight(kg): ");
                double weight = input.nextDouble();
                System.out.print("Enter height(m): ");
                double height = input.nextDouble();
                bmiValue = weight / Math.pow(height, 2);
                double roundedBmi = Math.round(bmiValue * 10) / 10.0;
                metricValue = Math.round(bmiValue); // integer BMI for code

                System.out.print("BMI: " + roundedBmi + "  Category: ");
                if (roundedBmi < 18.5)
                    System.out.println("Underweight");
                else if (roundedBmi < 25.0)
                    System.out.println("Normal");
                else if (roundedBmi < 30.0)
                    System.out.println("Overweight");
                else
                    System.out.println("Obese");

                bmiValue = roundedBmi; // store rounded for the summary
            }
            else if (choice == 2) {
                System.out.print("Enter required dosage (mg): ");
                double dosage = input.nextDouble();
                int tablets = (int) Math.ceil(dosage / 250.0);
                System.out.println("Number of tablets: " + tablets);
                metricValue = tablets;
            }
            else if (choice == 3) {
                System.out.print("Enter angle in degrees: ");
                double angleDeg = input.nextDouble();
                double rad = Math.toRadians(angleDeg);
                double sinVal = Math.round(Math.sin(rad) * 1000) / 1000.0;
                double cosVal = Math.round(Math.cos(rad) * 1000) / 1000.0;
                System.out.println("sin = " + sinVal + ", cos = " + cosVal);

                metricValue = Math.round(Math.sin(rad) * 100); // int value for code
            }
        }

        // TASK 3: ID Sanity Check
        char randomChar = (char) ('A' + rand.nextInt(26));
        String id = "" + randomChar;
        for (int i = 0; i < 4; i++) {
            int digit = rand.nextInt(7) + 3; // 3 to 9
            id += digit;
        }
        System.out.println("Generated ID: " + id);

        if (id.length() != 5) {
            System.out.println("Invalid length");
        } else if (!Character.isLetter(id.charAt(0))) {
            System.out.println("Invalid: first char must be a letter");
        } else if (!(Character.isDigit(id.charAt(1)) && Character.isDigit(id.charAt(2))
                && Character.isDigit(id.charAt(3)) && Character.isDigit(id.charAt(4)))) {
            System.out.println("Invalid: last 4 must be digits");
        } else {
            System.out.println("ID OK");
        }

        //TASK 4: Secure Display Code
        System.out.print("Enter your first name: ");
        String name = input.next();
        char base = Character.toUpperCase(name.charAt(0));
        char shifted = (char)('A' + (base - 'A' + 2) % 26);

        String lastTwo = id.substring(3); // last 2 characters
        String displayCode = shifted + lastTwo + "-" + (int)metricValue;
        System.out.println("Display Code: " + displayCode);

        //TASK 5: Service Summary
        switch (service) {
            case "TRIAGE":
                System.out.println("Summary: " + service + " | ID=" + id +
                        " | BMI=" + bmiValue + " | Code=" + displayCode);
                break;
            case "PHARMACY":
            case "LAB":
            case "COUNSELING":
                System.out.println("Summary: " + service + " | ID=" + id +
                        " | Code=" + displayCode);
                break;
        }

        input.close();//Scanner closing
    }
}
