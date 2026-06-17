import java.util.Scanner;

public class MainJavaInput {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);//ввод с консоли в программу
        System.out.println("Enter your name and surname: ");
        //String name = scan.next();// берет только первое слово до первого пробела
        String name = scan.nextLine();// уже полную строку
        System.out.println("Your name is " + name);

        System.out.println("Enter your age ");
        int age = scan.nextInt();// для intenger

        System.out.println("You are " + age + " years old");
    }
}
