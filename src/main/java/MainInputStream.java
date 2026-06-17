import java.io.*;// поставили звездочку

public class MainInputStream {
    public static void main(String[] args) {
        InputStreamReader is = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(is);//нужен чтобы читать строками а не символами
        System.out.print("Enter your name: ");
        String name = "";// добавили метод при наведении и нажатии  alt enter (surround with try catch)
        try {
            name = br.readLine();
            System.out.println("Name: " + name);

            System.out.println("Enter your age: ");
            String str = br.readLine();
            double age = Double.parseDouble(str);
            System.out.println("Age: " + age);

            System.out.println("Enter your ID: ");
            str = br.readLine();
            int id = Integer.parseInt(str);

            br.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
