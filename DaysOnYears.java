import java.util.Scanner;
public class DaysOnYears {
    public static void main(String[] agrs) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите год в формате yyyy");
    int year = scanner.nextInt();
    if ( year % 4 == 0 ){
        System.out.println("Год Високосный");
        System.out.println("366 Дней");
    } else { System.out.println("Год Невисокосный");
    System.out.println("365 Дней");}
        System.out.println("Хорошего дня");
    }
}