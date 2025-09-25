public class Main {
    public static void main(String[] args) {
        // Task 1
        System.out.println("Task 1");
        int amount = 0;
        int countMonth = 0;
        while (amount < 2459000) {
            amount += 15000;
            countMonth++;
            System.out.println("Месяц " + countMonth + ", сумма накоплений равна " + amount + " рублей");
        }

        // Task 2
        System.out.println("\nTask 2");
        int num = 1;
        while (num <= 10) {
            System.out.print(num + " ");
            num++;
        }
        System.out.println();
        for (int i = 10; i >= 1; i--) {
            System.out.print(i + " ");
        }

        // Task 3
        System.out.println("\nTask 3");
        int Ypopulation = 12_000_000;
        for (int year = 1; year <= 10; year++) {
            Ypopulation += (Ypopulation / 1000) * 17;
            Ypopulation -= (Ypopulation / 1000) * 8;
            System.out.println("Год " + year + ", численность населения составляет " + Ypopulation);
        }

        // Task 4
        System.out.println("\nTask 4");
        double depositAmount = 15_000;
        int monthCount = 0;
        while (depositAmount < 12_000_000) {
            depositAmount += depositAmount * 0.07;
            monthCount++;
            System.out.println("Месяц " + monthCount + ", сумма накоплений: " + depositAmount);
        }

        // Task 5
        System.out.println("\nTask 5");
        depositAmount = 15_000;
        monthCount = 0;
        while (depositAmount < 12_000_000) {
            depositAmount += depositAmount * 0.07;
            monthCount++;
            if (monthCount % 6 == 0)
                System.out.println("Месяц " + monthCount + ", сумма накоплений: " + depositAmount);
        }

        // Task 6
        System.out.println("\nTask 6");
        depositAmount = 15_000;
        int currentYears;
        for (int month = 1; month <= 9 * 12; month++) {
            currentYears = month / 12;
            depositAmount += depositAmount * 0.07;
            if (month % 6 == 0) {
                if (month - currentYears * 12 == 0)
                    System.out.println(currentYears + " год, сумма накоплений: " + depositAmount);
                else
                    System.out.println(currentYears + " год, " + (month - currentYears * 12) + " месяц, сумма накоплений: " + depositAmount);
            }
        }

        // Task 7
        System.out.println("\nTask 7");
        for (int dateFriday = 1; dateFriday <= 31; dateFriday += 7) {
            System.out.println("Сегодня пятница, " + dateFriday + "-е число. Необходимо подготовить отчёт");
        }

        // Task 8
        System.out.println("\nTask 8");
        int startYear = 2025 - 200;
        int endYear = 2025 + 100;
        for (int yearComet = 0; yearComet <= endYear; yearComet += 79) {
            if (yearComet >= startYear)
                System.out.println(yearComet);
        }
    }
}