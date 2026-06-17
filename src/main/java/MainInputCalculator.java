import java.util.Scanner;

public class MainInputCalculator {
    //а тут мы делаем run то есть задаем значения и возможность ввода данных в консоль
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);//ввод с консоли в программу

        System.out.println("Enter first number: ");
        double first = scan.nextDouble();

        System.out.println("Enter action(+,-,*,/): ");
        String action = scan.next();

        System.out.println("Enter second number: ");
        double second = scan.nextDouble();

        double res = calculator(first,action,second);
        System.out.println("The result is " + res);

        scan.close();


    }

    //тут пишем сам метод (функцию)
    public static double calculator(double a, String action, double b){
       double res = 0;
       switch (action){
           case "+": res = a+b; break;
           case "-": res = a-b; break;
           case "*": res = a*b; break;
           case "/": res = a/b; break;
           default:
               System.out.println("wrong action");
       }
       return res;
    }
}
