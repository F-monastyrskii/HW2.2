//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//1st task.
        int i = 123456;
        byte b = -120;
        short s = -32666;
        long l = -9223372036854775808L;
        float f = 3.8765432f;
        double d = 1.7976931348623157E308;
        System.out.printf("\nЗначение переменной i с типом int равно " + i +
                "\nЗначение переменной b с типом byte равно " + b +
                "\nЗначение переменной s с типом short равно " + s +
                "\nЗначение переменной l с типом long равно " + l +
                "\nЗначение переменной f с типом float равно " + f +
                "\nЗначение переменной d с типом double равно " + d );
        //2nd task
        i = 569;
        int ii = 27897;
        b = 67;
        s = -159;
        l = 987678965549L;
        f = 2.786f;
        d = 27.12;
        System.out.printf("\nЗначение переменной i с типом int равно " + i +
                "\nЗначение переменной ss с типом short равно " + ii +
                "\nЗначение переменной b с типом byte равно " + b +
                "\nЗначение переменной s с типом short равно " + s +
                "\nЗначение переменной l с типом long равно " + l +
                "\nЗначение переменной f с типом float равно " + f +
                "\nЗначение переменной d с типом double равно " + d );
        //3rd task
        byte pupilsLP = 23;
        byte pupilsAS = 27;
        byte pupilsEA = 30;
        int paperListTotal = 480;
        int paperListPerPupil = paperListTotal / (pupilsLP + pupilsAS + pupilsEA);
        System.out.println("\nНа каждого ученика рассчитано " + paperListPerPupil + " листов бумаги ");
        //4th task
        byte perTwoMinutesProductivity = 16;
        int perTwentyMinutesProductivity = perTwoMinutesProductivity * 10;
        int perDayProductivity = perTwentyMinutesProductivity * 72;
        int perThreeDaysProductivity = perDayProductivity * 3;
        int perMonthProductivity = (perThreeDaysProductivity * 10) + perDayProductivity;//при условии если речь идёт
        // про месяц в котором 31 день ( Январь, март, май, июль, август, октябрь и декабрь)
        System.out.println("За 2 минуты машина произвела " + perTwoMinutesProductivity + " штук бутылок»");
        System.out.println("За 20 минут машина произвела " + perTwentyMinutesProductivity + " штук бутылок»");
        System.out.println("За день машина произвела " + perDayProductivity + " штук бутылок»");
        System.out.println("За 3 дня машина произвела " + perThreeDaysProductivity + " штук бутылок»");
        System.out.println("За месяц машина произвела " + perMonthProductivity + " штук бутылок»");
        //5th task
        byte totalPaintCans = 120;
        byte whitePaintCanPerClass = 2;
        byte brownPaintCanPerClass = 4;
        int amountOfClasses = totalPaintCans / (whitePaintCanPerClass + brownPaintCanPerClass);
        int whitePaintCanPerClassTotal = whitePaintCanPerClass * amountOfClasses;
        int brownPaintCanPerClassTotal = brownPaintCanPerClass * amountOfClasses;
        System.out.println("В школе, где " + amountOfClasses + " классов, нужно " + whitePaintCanPerClassTotal + " банок белой краски и " + brownPaintCanPerClassTotal + " банок коричневой краски");
        //6th task
        int bananaNetWeightPerBreakfastGr = 5 * 80; //5бананов по 80 гр каждый
        int milkNetWeightPerBreakfastGr = 2 * 105; //200 мл молока (100 мл = 105 грамм)
        int iceCreamNetWeightPerBreakfastGr = 2 * 100; //2 брикета по 100 грамм
        int eggsNetWeightPerBreakfastGr = 4 * 70; //4 яйца (1 яйцо — 70 грамм)
        int netWeightPerBreakfastGr = bananaNetWeightPerBreakfastGr + milkNetWeightPerBreakfastGr + iceCreamNetWeightPerBreakfastGr + eggsNetWeightPerBreakfastGr;
        double netWeightPerBreakfastKg = netWeightPerBreakfastGr / 1000.0;
        System.out.println("Масса нетто 1 порции завтрака составляет " + netWeightPerBreakfastGr + "грамм (" + netWeightPerBreakfastKg + "кг)");
        //7th task
        byte targetTotalWeightLossKg = 7;
        int easyWeightLossPerDayGr = 250;
        int hardWeightLossPerDayGr = 500;
        int weightLossPeriodEasy = targetTotalWeightLossKg * 1000 / easyWeightLossPerDayGr;
        int weightLossPeriodHard = targetTotalWeightLossKg * 1000 / hardWeightLossPerDayGr;
        int avarageWeightLossPeriod = (weightLossPeriodEasy + weightLossPeriodHard) / 2;
        System.out.println("\n" + weightLossPeriodEasy + " дней уйдет на похудение, если спортсмен будет терять каждый день по 250 грамм." +
                "\n" + weightLossPeriodHard + " дней уйдет на похудение, если спортсмен будет терять каждый день по 500 грамм." +
                "\nВ среднем чтобы добиться результата похудения потребуется " + avarageWeightLossPeriod + "день");
        //8th task
        int mashaPerMonthCurrent = 67760;
        int denisPerMonthCurrent = 83690;
        int kristinaPerMonthCurrent = 76230;
        double mashaPerMonthUpdated = mashaPerMonthCurrent * 1.1;
        double denisPerMonthUpdated = denisPerMonthCurrent * 1.1;
        double kristinaPerMonthUpdated = kristinaPerMonthCurrent * 1.1;
        double mashaYearDiff =  (mashaPerMonthUpdated - mashaPerMonthCurrent) * 12;
        double denisYearDiff =  (denisPerMonthUpdated - denisPerMonthCurrent) * 12;
        double kristinaYearDiff = (kristinaPerMonthUpdated - kristinaPerMonthCurrent) * 12;
        //в выводе стоит выполнить приведение к типу иначе в выводе будут некорректно отображаться полученные значения
        System.out.println("\nМаша теперь получает " + (int)mashaPerMonthUpdated + " рублей. Годовой доход вырос на " + (int)mashaYearDiff + " рублей");
        System.out.println("Денис теперь получает " + (int)denisPerMonthUpdated + " рублей. Годовой доход вырос на " + (int)denisYearDiff + " рублей");
        System.out.println("Кристина теперь получает " + (int)kristinaPerMonthUpdated + " рублей. Годовой доход вырос на " + (int)kristinaYearDiff + " рублей");
    }
}