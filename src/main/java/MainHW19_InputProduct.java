import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class MainHW19_InputProduct {

    public static void main(String[] args) {

        ArrayList<Product_HW19> superMarket = new ArrayList<>();
                InputStreamReader is = new InputStreamReader(System.in);
        BufferedReader scan = new BufferedReader(is);
        while (true) {
            Product_HW19 pr = getProduct_HW19();
            superMarket.add(pr);
            System.out.print("Do you want to add one more product? Yes or No: ");
            String answer = null;
            try {
                answer = scan.readLine();
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
            if (answer.equalsIgnoreCase("no"))
                break;
        }
        printSuperMarket(superMarket);
    }

    private static void printSuperMarket(ArrayList<Product_HW19> superMarket) {
        for (Product_HW19 p : superMarket) {
            System.out.println(p);
        }
    }

    private static Product_HW19 getProduct_HW19() {

        InputStreamReader is = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(is);
        Product_HW19 pr = null;

        try {
            System.out.println("Enter name of product: ");
            String name = br.readLine();

            System.out.println("Enter code of product: ");
            String str = br.readLine();
            int code = Integer.parseInt(str);

            System.out.println("Enter price of product: ");
            str = br.readLine();
            double price = Double.parseDouble(str);

            pr = new Product_HW19(name,code,price);

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        return  pr;

    }
}

/*
HW19
ArrayList<Product>
Product
--------
name (String)
code (int)
price(double)

input ->
add number products use sreams
and
add to list

printLists
 */
