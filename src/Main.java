import java.util.InputMismatchException;
import java.util.Scanner;

class Main{
    public static void main() {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Welcome the fredy pizzas");
        System.out.print("How many pizza you order? ");
        int pQuantity= scanner.nextInt();
        while (!(pQuantity==0)){
            System.out.print("Do you want normal or deluxe pizza(1/2): ");
            try{
                int choice= scanner.nextInt();
                System.out.print("Veggie(true/false): ");
                boolean veggie=scanner.nextBoolean();

                System.out.print("Add cheese(true/false): ");
                boolean cheese= scanner.nextBoolean();

                System.out.print("Add extra toppings(true/false): ");
                boolean topping=scanner.nextBoolean();

                System.out.print("Take away(true/false): ");
                boolean takeAway=scanner.nextBoolean();

                if (choice==1){
                    Pizza pizza=new Pizza(veggie);
                    if (cheese){
                        pizza.addExtraCheese();
                    }if (topping){
                        pizza.addExtraToppings();
                    }if (takeAway){
                        pizza.takeAway();
                    }
                    System.out.println(pizza.getBill());
                    pQuantity-=1;
                } else if (choice==2) {
                    DeluxePizza pizza=new DeluxePizza(veggie);
                    if (cheese){
                        pizza.addExtraCheese();

                    }if (topping){
                        pizza.addExtraToppings();
                    }if (takeAway){
                        pizza.takeAway();
                    }
                    System.out.println(pizza.getBill());
                    pQuantity-=1;
                }

            }catch (InputMismatchException e){
                System.out.println("Wrong choice.");
                scanner.nextLine();
                continue;
            }
        }

    }
}
