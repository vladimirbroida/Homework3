//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int hours = 500;
        System.out.println("Значение переменной hours с типом int равно " + hours);
        byte students = 50;
        System.out.println("Значение переменной students с типом byte равно " + students);
        short salary = 5000;
        System.out.println("Значение переменной salary с типом short равно " + salary);
        long minutes = 500000000L;
        System.out.println("Значение переменной minutes с типом long равно " + minutes);
        float kg = 5.55F;
        System.out.println("Значение переменной kg с типом float равно " + kg);
        double pounds = 3.1415926;
        System.out.println("Значение переменной pounds с типом double равно " + pounds);

        //задача 2
        float a = 27.12F;
        long b = 987678965549L;
        float c = 2.786F;
        short d = 569;
        short e = -159;
        short f = 27897;
        byte g = 67;

        //задача 3
        byte classLyda = 23;
        byte classAnna = 27;
        byte classKate = 30;
        int totalStudentes = classAnna + classKate + classLyda;
        System.out.println(totalStudentes);
        short totalPages = 480;
        int pagesPerStudents = totalPages / totalStudentes;
        System.out.println("На каждого ученика рассчитано " + pagesPerStudents + " листов бумаги");

        //задача 4
        byte botles = 16;
        byte minutes1 = 2;
        int botlesPerMinutes1 = botles / minutes1;
        byte minutes20Minutes = 20;
        short minutesPerDay = 24 * 60;
        int minutes3Days = minutesPerDay * 3;
        int minutesPerMonth = minutesPerDay * 30;
        int botles20Minutes = botlesPerMinutes1 * minutes20Minutes;
        int botlesPerDay = botlesPerMinutes1 * minutesPerDay;
        int botles3Days = botlesPerDay * 3;
        int botles3Days1 = botlesPerMinutes1 * minutes3Days;
        int botlesPerMonth = botlesPerMinutes1 * minutesPerMonth;
        System.out.println("За 20 минут машина произвела" + botles20Minutes + " штук бутылок");
        System.out.println("За 1 день машина произвела" + botlesPerDay + " штук бутылок");
        System.out.println("За 3 дня машина произвела" + botles3Days + " штук бутылок");
        System.out.println("За 3 дня машина произвела" + botles3Days1 + " штук бутылок");
        System.out.println("За 30 дней машина произвела" + botlesPerMonth + " штук бутылок");


        //задача 5
        byte white1Class = 2;
        byte brown1Class = 4;
        byte totalPaint = 120;
        int paint1Class = white1Class + brown1Class;
        int classes = totalPaint / paint1Class;
        int totalWhite = classes * white1Class;
        int totalBrown = classes * brown1Class;
        System.out.println("В школе, где " + classes + " классов, нужно " + totalWhite + " банок белой краски и " + totalBrown + " банок коричневой краски");

        //задача 6
        byte amountBanan = 5;
        byte weightBanan = 80;
        byte amountMilk = 2;
        byte weightMilk = 105;
        byte amountIceCream = 2;
        byte weightIceCream = 100;
        byte amountEgg = 4;
        byte weightEgg = 70;
        int breackfast = amountBanan * weightBanan + amountMilk * weightMilk + amountIceCream * weightIceCream + amountEgg * weightEgg;
        float breackfastKg = breackfast / 1000F;
        System.out.println("Завтрак в граммах = " + breackfast + " Завтрак в килограммах " + breackfastKg);

        //задача 7
        short weightLoss = 7000;
        short weigtLossDay1 = 250;
        short weightLossDay2 = 500;
        int daysNeeded1 = weightLoss / weigtLossDay1;
        int daysNeeded2 = weightLoss / weightLossDay2;
        float daysNeededAverage = (daysNeeded1 + daysNeeded2) / 2F;
        System.out.println("При 250 грамм в день " + daysNeeded1 + " дней. При 500 граммах в день " + daysNeeded2 + "дней. В среднем " + daysNeededAverage + " дней");

        //задача 8
        int mashaWage = 67760;
        int denisWage = 83690;
        int kristinaWage = 76230;
        int mashaWageYr = mashaWage * 12;
        int denisWageYr = denisWage * 12;
        int kristinaWageYr = kristinaWage * 12;
        float mashaWageRise = mashaWage * 1.1F;
        float denisWageRise = denisWage * 1.1F;
        float kristinaWageRise = kristinaWage * 1.1f;
        float mashaYrIncrease = (mashaWageRise - mashaWage) * 12;
        float denisYrIncrease = (denisWageRise - denisWage) * 12;
        float kristinaYrIncrease = (kristinaWageRise - kristinaWage) * 12;
        System.out.println("Маша теперь получает " + mashaWageRise + " рублей. Годовой доход вырос на " + mashaYrIncrease + " рублей");
        System.out.println("Денис теперь получает " + denisWageRise + " рублей. Годовой доход вырос на " + denisYrIncrease + " рублей");
        System.out.println("Кристина теперь получает " + kristinaWageRise + " рублей. Годовой доход вырос на " + kristinaYrIncrease + " рублей");
    }
}
