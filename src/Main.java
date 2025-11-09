import java.util.Scanner;

public class Main{

    // WEIGHT CONVERTOR

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        int choice;
        double weight;
        double newWeight;

        System.out.println();
        System.out.println("------------Weight Conversion Program------------");
        System.out.println("              1:Convert lbs to kg");
        System.out.println("              2:Convert kg to lbs");
        System.out.println("-------------------------------------------------");

        System.out.print("Enter Your Choice  :");
        choice = scanner.nextInt();

        if(choice==1){

            System.out.print("Enter the weight in lbs : ");
            weight = scanner.nextDouble();

            newWeight = weight * 0.453592;

            System.out.printf("Weight(in kg)           : %.2f\n",newWeight);
            System.out.println("-------------------------------------------------");
        }
        else if(choice==2){
            System.out.print("Enter the weight in kg : ");
            weight = scanner.nextDouble();

            newWeight = weight * 2.20462;

            System.out.printf("Weight(in lbs)         : %.2f\n",newWeight);
            System.out.println("-------------------------------------------------");
        }
        else{
            System.out.println("Invalid Input.Enter Again.");
            System.out.println("-------------------------------------------------");

        }

        scanner.close();
    }
}