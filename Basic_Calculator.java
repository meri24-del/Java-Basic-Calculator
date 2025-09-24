import java.util.Scanner;

public class Basic_Calculator {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String choice;
        String again;
        float first_number = 0;
        float second_number = 0;
        String numberRegex = "-?\\d+(\\.\\d+)?";

        System.out.println("=============================");
        System.out.println("|      Basic Calculator     |");
        System.out.println("=============================");
        do {

            while (true) {
                System.out.println("Choose an operation:");
                System.out.println("1. Addition");
                System.out.println("2. Subtraction");
                System.out.println("3. Multiplication");
                System.out.println("4. Division");
                System.out.print("Enter choice (1-4): ");
                choice = scan.nextLine();

                if (choice.isEmpty()) {
                    System.out.println(" Please choose an operation (cannot be empty).");
                    continue;
                }

                if (!choice.matches("[1-4]")) {
                    System.out.println(" Invalid choice. Please enter 1, 2, 3, or 4.");
                    continue;
                }

                break;
            }

            System.out.println("You chose option " + choice);

            switch (choice){
                case "1": {
                    String first_temp;
                    String second_temp;
                    do { 
                        System.out.print("Enter First Number: ");
                        first_temp = scan.nextLine();
                        System.out.print("Enter Second Number: ");
                        second_temp = scan.nextLine();
                        if (!first_temp.matches(numberRegex) || !second_temp.matches(numberRegex)){
                            System.out.println("Please enter valid numbers (decimals and negatives allowed).");
                        } else {
                            first_number = Float.parseFloat(first_temp);
                            second_number = Float.parseFloat(second_temp);
                        }
                    
                    } while (!first_temp.matches(numberRegex) || !second_temp.matches(numberRegex));

                    System.out.println("Addition Result: " + (first_number + second_number));
                    break;
                }
                case "2":{
                    String first_temp;
                    String second_temp;
                    do { 
                        System.out.print("Enter First Number: ");
                        first_temp = scan.nextLine();
                        System.out.print("Enter Second Number: ");
                        second_temp = scan.nextLine();
                        if (!first_temp.matches(numberRegex) || !second_temp.matches(numberRegex)){
                            System.out.println("Please enter valid numbers (decimals and negatives allowed).");
                        } else {
                            first_number = Float.parseFloat(first_temp);
                            second_number = Float.parseFloat(second_temp);
                        }
                    
                    } while (!first_temp.matches(numberRegex) || !second_temp.matches(numberRegex));

                    System.out.println("Subtraction Result: " + (first_number - second_number));
                    break;
                }
                case "3":{
                    String first_temp;
                    String second_temp;
                    do { 
                        System.out.print("Enter First Number: ");
                        first_temp = scan.nextLine();
                        System.out.print("Enter Second Number: ");
                        second_temp = scan.nextLine();
                        if (!first_temp.matches(numberRegex) || !second_temp.matches(numberRegex)){
                            System.out.println("Please enter valid numbers (decimals and negatives allowed).");
                        } else {
                            first_number = Float.parseFloat(first_temp);
                            second_number = Float.parseFloat(second_temp);
                        }
                    
                    } while (!first_temp.matches(numberRegex) || !second_temp.matches(numberRegex));

                    System.out.println("Multiplication Result: " + (first_number * second_number));
                    break;
                }
                case "4":{
                    String first_temp;
                    String second_temp;
                    do { 
                        System.out.print("Enter First Number: ");
                        first_temp = scan.nextLine();
                        System.out.print("Enter Second Number: ");
                        second_temp = scan.nextLine();
                        if (!first_temp.matches(numberRegex) || !second_temp.matches(numberRegex)){
                            System.out.println("Please enter valid numbers (decimals and negatives allowed).");
                        } else {
                            first_number = Float.parseFloat(first_temp);
                            second_number = Float.parseFloat(second_temp);
                        }
                    
                    } while (!first_temp.matches(numberRegex) || !second_temp.matches(numberRegex));

                    if (second_number == 0){
                        System.out.println("Cannot divide by zero.");
                    } else {
                        System.out.println("Division Result: " + (first_number / second_number));
                    }
                    break;
                }
            }

            System.out.print("Do you want to calculate again? (yes/no): ");
            again = scan.nextLine().toLowerCase();

        } while (again.equals("yes"));

        System.out.println("Calculator closed. Goodbye!");
        scan.close();
    }
}