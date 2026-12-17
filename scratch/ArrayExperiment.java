import java.util.Scanner;

public class ArrayExperiment {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        int[] numbers = new int[5];
        numbers[0] = 42;
        numbers[1] = 13;
        numbers[2] = 12;
        numbers[3] = 7;
        numbers[4] = 1;

        System.out.println("Which index should we access? ");
        int index = Integer.valueOf(reader.nextLine());
        
        System.out.println("Should we multiply it? ");
        
        if (reader.nextLine().equals("yes")) {
            System.out.println("By what factor? ");
            int factor = Integer.valueOf(reader.nextLine());
            reader.close();
            
            System.out.println(numbers[index]*factor);
        }
        
        else if (reader.nextLine().equals("no")) {
            reader.close();
            System.out.println(numbers[index]);
        }
        
        else {
            System.out.println("error");
            reader.close();
            System.out.println(0);
        }
    }
}