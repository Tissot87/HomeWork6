public class Main {

    public static void main(String[] args) {

        //Task 1
        System.out.println("Task 1");
        System.out.println("  ");

        int firstFriday = 6;
        int countDay = 1;

        for (int i = 1; i <= 31; i++){

            if ((countDay - firstFriday) % 7 == 0){
                System.out.println("Сегодня пятница, " + countDay + "-е число. " +
                        "Необходимо подготовить отчет");
            }

            countDay++;
        }

        //Task 2
        System.out.println("  ");
        System.out.println("Task 2");
        System.out.println("  ");

        int distance = 0;
        int marathonDistance = 42195;

        do {
            System.out.println("Держитесь! Осталось " + (marathonDistance - distance) + " метров");
            distance = distance + 500;

        } while (distance < marathonDistance);

        for (; distance < marathonDistance;){
            System.out.println("Держитесь! Осталось " + (marathonDistance - distance) + " метров");
            distance = distance + 500;
        }

        //Task 3
        System.out.println("  ");
        System.out.println("Task 3");
        System.out.println("  ");

        int parkingCost = 100;
        int parkingDays = 0;
        int budget = 10;

        while (budget >= parkingCost){
            parkingDays++;
            if (parkingDays % 5 == 0) {
            continue;
            }
            budget = budget - parkingCost;

        }

        for (;budget >= parkingCost; ){
            parkingDays++;
            if (parkingDays % 5 == 0) {
                continue;
            }
            budget = budget - parkingCost;
        }

        System.out.println("Бюджета хватит на " + parkingDays + " дней");


        //Task 4
        System.out.println("  ");
        System.out.println("Task 4");
        System.out.println("  ");

        int month = 0;
        int total = 0;
        int monthlyFee = 15000;

        while (true){
            month++;
            total = total + monthlyFee;

            if (month % 6 == 0){
                total = total + ((total / 100) * 7);
            }

            System.out.println("За " + month + " месяцев накоплено " + total );

            if (total >= 12000000){
                break;
            }
        }

        //Task 5
        System.out.println("  ");
        System.out.println("Task 5");
        System.out.println("  ");

        int charge = 20;
        int minute = 0;
        int overheats = 0;

        while (charge < 100 && overheats <= 3){
            charge = charge + 2;
            minute++;

            if (minute % 10 == 0){
                System.out.println("Перегрев");
                minute = minute + 2;
                overheats++;
                continue;
            }

            if (overheats == 3){
                System.out.println("Зарядка закончена досрочно");
                break;
            }


        }

        System.out.println("Время зарядки составило " + minute + " минут");
    }
}
