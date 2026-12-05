import  java.util.Scanner;
public class Exercise3 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int max,min;

        int[] marks = new int[10];

        for(int i=0; i<10;i++){
            System.out.print("Input marks for student "+(i+1)+" : ");
            marks[i] = input.nextInt();
        }
        max = marks[0];
        for(int i=0; i<10;i++){
            if(marks[i]>max){
                max = marks[i];
            }
        }
        System.out.println("Max = " + max);

        min = marks[0];
        for(int i=0; i<10;i++){
            if(marks[i]<max){
                min = marks[i];
            }
        }
        System.out.println("Min = " + min);
    }
}