import java.util.Scanner;

public class Main {
    public static int calculation(int y){
        if (y%400==0){
            return 366;
        }
        else if (y%100==0){
            return 365;
        }
        else if (y%4==0){
            return 366;
        }
        else {
            return 365;
        }
    }
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int count =0;
        while(true){
            System.out.println("Введи год:");
            int year = scanner.nextInt();
            System.out.println("Введи количество дней в году:");
            int days= scanner.nextInt();
            if (calculation(year)==days){
                count++;
                continue;
            }
            else {
                System.out.println("Неправильно! В этом году "+calculation(year)+" дней");
                System.out.println("Набрано очков: "+count);
                break;
            }
        }
    }
}

