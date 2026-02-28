import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StepTracker stepTracker = new StepTracker(sc);

        while (true) {
            printMenu();

            int command = sc.nextInt();
            if (command == 1) {
                stepTracker.addNewNumberStepsPerDay();
            } else if (command == 2) {
                stepTracker.changeStepGoal();
            } else if (command == 3) {
                stepTracker.printStatistics();
            } else if (command == 4) {
                System.out.println("Пока!");
                sc.close();
                return;
            } else {
                System.out.println("Такой команды нет");
            }
        }
    }

    static void printMenu() {
        System.out.println("Здравствуйте! Введите номер команды для его выполнения.");
        System.out.println("СПИСОК КОМАНД:");
        System.out.println("1 ввести количество шагов за определённый день;");
        System.out.println("2 изменить цель по количеству шагов в день;");
        System.out.println("3 напечатать статистику за определённый месяц;");
        System.out.println("4 выйти из приложения.");
    }
}
