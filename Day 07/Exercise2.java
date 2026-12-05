import  java.util.Scanner;
public class Exercise2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int total = 0;

        int[] marks = new int[10];

        for(int i=0; i<10;i++){
            System.out.print("Input marks for student "+(i+1)+" : ");
            marks[i] = input.nextInt();
        }

        for(int i=0; i<10;i++){
            total += marks[i];
        }
        System.out.println("Total = " + total);
    }
}