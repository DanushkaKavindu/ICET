import  java.util.Scanner;
public class Exercise1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int total = 0;

        int[] marks = new int[10];

        System.out.print("Input marks for student 1 : ");
        marks[0] = input.nextInt();

        System.out.print("Input marks for student 2 : ");
        marks[1] = input.nextInt();

        System.out.print("Input marks for student 3 : ");
        marks[2] = input.nextInt();

        System.out.print("Input marks for student 4 : ");
        marks[3] = input.nextInt();

        System.out.print("Input marks for student 5 : ");
        marks[4] = input.nextInt();

        System.out.print("Input marks for student 6 : ");
        marks[5] = input.nextInt();

        System.out.print("Input marks for student 7 : ");
        marks[6] = input.nextInt();

        System.out.print("Input marks for student 8 : ");
        marks[7] = input.nextInt();

        System.out.print("Input marks for student 9 : ");
        marks[8] = input.nextInt();

        System.out.print("Input marks for student 10 : ");
        marks[9] = input.nextInt();

        total+=marks[0];
        total+=marks[1];
        total+=marks[2];
        total+=marks[3];
        total+=marks[4];
        total+=marks[5];
        total+=marks[6];
        total+=marks[7];
        total+=marks[8];
        total+=marks[9];
    }
}