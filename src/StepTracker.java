import java.util.Scanner;

public class StepTracker {

    Scanner sc;
    MonthData[] monthToData = new MonthData[12];
    int goalByStepsPerDay = 10_000;
    Converter converter = new Converter();

    StepTracker(Scanner scan) {
        sc = scan;

        for (int i = 0; i < monthToData.length; i++) {
            monthToData[i] = new MonthData();
        }
    }

    void addNewNumberStepsPerDay() {

        int month;
        int day;
        int steps;

        System.out.println("Введите номер месяца");
        int date = sc.nextInt();
        if (date >= 1 && date <= 12) {
            month = date;
        } else {
            System.out.println("Понимаю вас. Тоже хочу, чтобы было больше времени, но такой месяц нам не пойдёт.");
            return;
        }

        System.out.println("Введите день от 1 до 30 (включительно)");
        date = sc.nextInt();
        if (date >= 1 && date <= 30) {
            day = date;
        } else {
            System.out.println("Нет-нет-нет, ни больше 30, ни меньше 1.");
            return;
        }

        System.out.println("Введите количество шагов");
        date = sc.nextInt();
        if (date >= 0) {
            steps = date;
        } else {
            System.out.println("... Ну это уже ломает законы термодинамики, такого нам не надо.");
            return;
        }

        // Получение соответствующего объекта MonthData из массива
        MonthData monthData = monthToData[month - 1];
        // Сохранение полученных данных
        monthData.days[day - 1] = steps;
    }

    void changeStepGoal() {
        int setGoal = sc.nextInt();
        if (setGoal > 0) {
            goalByStepsPerDay = setGoal;
        } else {
            System.out.println("Придумайте что-нибудь реалистичнее.");
        }
    }

    void printStatistics() {
        System.out.println("Введите число месяца");
        int month = sc.nextInt();
        if (month <= 1 || month >= 12) {
            System.out.println("Увы, такого месяца нет. Попробуйте ЕЩЁ РАЗ");
            return;
        }

        MonthData monthData = monthToData[month - 1];

        int sumSteps = 0;
        for (int i = 0; i < monthData.days.length; i++) {
            sumSteps += monthData.days[i];
        }

        monthData.printDaysAndStepsFromMonth();
        monthData.sumStepsFromMonth();
        monthData.maxSteps();
        converter.convertToKm(sumSteps);
        converter.convertStepsToKilocalories(sumSteps);
        monthData.bestSeries(goalByStepsPerDay);

        System.out.println();
    }
}
