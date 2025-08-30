//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        {
            System.out.println("Задача 1");
            int salary = 15000;
            int total = 0;
            int target = 2_459_000;
            int month = 0;
            while (total < target) {
                month++;
                total += salary;
                System.out.println("Месяц " + month + ", сумма накоплений равна " + total + " рублей");
            }
        }

        System.out.println("Задача 2");

        int i = 1;
        while (i <= 10) {
            System.out.print(i + " ");
            i++;
        }
        System.out.println();

        for (int b = 10; b >= 1; b--) {
            System.out.print(b + " ");
        }
        System.out.println();
        {
            System.out.println("Задача 3");
            int y = 12_000_000;
            int birthRatePer1000 = 17;
            int deathRatePer1000 = 8;
            int years = 10;
            int year = 1;
            while (year <= years) {
                int result = (y * (birthRatePer1000 - deathRatePer1000)) / 1000;
                y += result;
                System.out.println("Год " + year + ", численность населения составляет " + y);
                year++;
            }
        }
        {
            System.out.println("Задача 4");

            int firstDep = 15_000;
            int purpose = 12_000_000;
            double percents = 0.07;
            int month = 0;
            int currentPurpose = firstDep;
            while (currentPurpose < purpose) {
                month++;
                currentPurpose *= (1 + percents);
                System.out.println("Месяц " + month + ", сумма накоплений равна " + currentPurpose + " рублей");
            }
        }
        {
            System.out.println("Задача 5");
            int firstDep = 15_000;
            int purpose = 12_000_000;
            double percents = 0.07;
            int month = 0;
            int currentPurpose = firstDep;
            while (currentPurpose < purpose) {
                month++;
                currentPurpose *= (1 + percents);
                if (month % 6 == 0) {
                    System.out.println("Месяц " + month + ", сумма накоплений равна " + currentPurpose + " рублей");
                }
            }
        }
        System.out.println("Задача 6");
        double money = 15_000;
        int month = 1;
        int years = 9;
        int months = years * 12;

        while (month <= months) {
            money = money * 1.07;
            if (month % 6 == 0) {
                System.out.println("Полгода " + month + ": " + (int)money + " рублей");
            }
            month++;
        }
        System.out.println("Задача 7");
        int firstFriday = 5;
        int daysInMonth = 31;

        for (int day = firstFriday; day <= daysInMonth; day += 7) {
            System.out.println("Сегодня пятница, " + day + "-е число. Необходимо подготовить отчет");
        }
        System.out.println("Задача 8");
        int currentYear = 2025;
        int startYear = currentYear - 200;
        int endYear = currentYear + 100;
        int firestCometYear = 0;
        while (firestCometYear < startYear) {
            firestCometYear += 79;
        }
        for (int year = firestCometYear; year <= endYear; year += 79) {
            System.out.println(year);
        }
    }
}