import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class StepTracker {

    HashMap<Integer, MonthData> monthToData = new HashMap<Integer, MonthData>();
    int targetSteps = 10000;

    public StepTracker() {
        for (int i = 0; i < 12; i++) {
            monthToData.put(i, new MonthData());
        }
    }

    void changeTargetSteps(int userTargetSteps){

        targetSteps = userTargetSteps;

    }

    class MonthData {
        // Заполните класс самостоятельно
        int[] daysOfMonth;

        public MonthData(){

            daysOfMonth = new int[30];

            for (int i = 0; i < daysOfMonth.length; i++){
                daysOfMonth[i] = 0;
            }
        }

    }

    void getListMonths(){

        System.out.println("1 - Январь");
        System.out.println("2 - Февраль");
        System.out.println("3 - Март");
        System.out.println("4 - Апрель");
        System.out.println("5 - Май");
        System.out.println("6 - Июнь");
        System.out.println("7 - Июль");
        System.out.println("8 - Август");
        System.out.println("9 - Сентябрь");
        System.out.println("10 - Октябрь");
        System.out.println("11 - Ноябрь");
        System.out.println("12 - Декабрь");

    }

    void GetDaysOfMonth(){

        String dayMonthStr = "";
        for (int i = 0; i < 30; i++){
            dayMonthStr = dayMonthStr + (i + 1) + " день; ";
        }
        System.out.println(dayMonthStr);
    }

    void saveCountStepsByDay(int month, int day, int steps){

        MonthData m = monthToData.get(month-1);
        m.daysOfMonth[day-1] = steps;

    }

    void countStepByDayForMonth(int month){

        String statMonthByStep = "";

        MonthData m = monthToData.get(month-1);

        for (int i = 0; i < m.daysOfMonth.length; i++){
            statMonthByStep += (i + 1) + " день: " + m.daysOfMonth[i] + ", ";
        }

        System.out.println(statMonthByStep);
    }

    void getAvgSumCountStepsMon(int month){

        int sumSteps = 0;
        int countDays = 0;
        int avgSteps = 0;
        double distance = 0;
        int stepCal = 50;

        MonthData m = monthToData.get(month-1);
        for (int mon : m.daysOfMonth){

            sumSteps += mon;
            countDays += 1;

        }

        avgSteps = sumSteps / countDays;
        distance = (double)sumSteps * 0.00075;
        stepCal *= sumSteps;

        System.out.println(" - За месяц пройдено: " + sumSteps);
        System.out.println(" - Среднее количество шагов за месяц: " + avgSteps);
        System.out.println(" - Пройденная дистанция за месяц: " + distance + " (км)");
        System.out.println(" - Количество сожженых килокаллорий: " + (double)stepCal / 1000);

    }

    void getMaxStepsMon(int month){

        MonthData m = monthToData.get(month-1);
        int maxSteps = 0;
        int bestSeriesLength = 0;
        int currentSeriesLength = 0;

        for (int i = 0; i < m.daysOfMonth.length; i++){

            if(m.daysOfMonth[i] > maxSteps){
                maxSteps = m.daysOfMonth[i];
            }

            if(m.daysOfMonth[i] > targetSteps){

                currentSeriesLength++;
                if(currentSeriesLength > bestSeriesLength){
                    bestSeriesLength = currentSeriesLength;
                }

            }
            else{
                currentSeriesLength = 0;
            }

        }

        System.out.println(" - Максимально пройденное количество шагов в месяце: " + maxSteps);
        System.out.println(" - Лучшая серия: " + bestSeriesLength + " подряд идущих дней в течении которых, " +
                "количество шагов за день было выше " + targetSteps + " шагов за день");
    }

}
